D ?= $(shell date +%Y%m%d)
cputest:
	./mill cpu.test
soctest:
	./mill soc.test
update:
	cd .. && tclsh update.tcl $(D) && cd SoC