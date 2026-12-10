set progress $argv
set now [clock format [clock seconds] -format "%Y-%m-%d %H:%M:%S"]
set fh [open "README.md" a]
fconfigure $fh -encoding utf-8 -translation lf
puts $fh "\n |$now|$argv|"
close $fh
exec bash -c "git add . && git commit -m '$now' && git push"