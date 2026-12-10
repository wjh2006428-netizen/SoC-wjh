set progress $argv
set now [clock format [clock seconds] -format "%Y-%m-%d %H:%M:%S"]
set path "README.md"
set fh [open $path a]
fconfigure $fh -encoding utf-8 -translation lf
puts $fh "|$now|$argv|"
close $fh
if {[catch {
    exec bash -c "git add . && git commit -m '$now' && git push" 2>@1
} err]} {
    set fh [open $path r]
    fconfigure $fh -encoding utf-8
    set content [read $fh]
    close $fh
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
    catch {exec git reset -q -- $path}
    puts stderr "git 执行失败，已删除追加行：$err"
    exit 1
}