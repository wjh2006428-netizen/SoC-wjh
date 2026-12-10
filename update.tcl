set progress $argv
set now [clock format [clock seconds] -format "%Y-%m-%d %H:%M:%S"]
set path "README.md"

# 追加记录
set fh [open $path a]
fconfigure $fh -encoding utf-8 -translation lf
puts $fh "|$now|$argv|"
close $fh

# 执行 git，失败则删掉刚追加的最后一行并退出
if {[catch {
    exec bash -c "git add . && git commit -m '$now' && git push"
} err]} {
    set fh [open $path r]
    fconfigure $fh -encoding utf-8
    set content [read $fh]
    close $fh

    # 去掉末尾换行后，截断到最后一个 "\n"（即删掉最后一行，保留原有换行）
    set content [string trimright $content "\n"]
    set idx [string last "\n" $content]
    if {$idx >= 0} {
        set content [string range $content 0 $idx]
    } else {
        set content ""
    }

    set fh [open $path w]
    fconfigure $fh -encoding utf-8 -translation lf
    puts -nonewline $fh $content
    close $fh

    # 若已 git add 进暂存区，也撤掉
    catch {exec git reset -q -- $path}

    puts stderr "git 执行失败，已删除追加行：$err"
    exit 1
}