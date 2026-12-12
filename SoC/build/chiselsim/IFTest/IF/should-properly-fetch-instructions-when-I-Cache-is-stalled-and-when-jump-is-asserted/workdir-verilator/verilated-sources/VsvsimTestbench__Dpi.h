// Verilated -*- C++ -*-
// DESCRIPTION: Verilator output: Prototypes for DPI import and export functions.
//
// Verilator includes this file in all generated .cpp files that use DPI functions.
// Manually include this file where DPI .c import functions are declared to ensure
// the C functions match the expectations of the DPI imports.

#ifndef VERILATED_VSVSIMTESTBENCH__DPI_H_
#define VERILATED_VSVSIMTESTBENCH__DPI_H_  // guard

#include "svdpi.h"

#ifdef __cplusplus
extern "C" {
#endif


    // DPI EXPORTS
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:39:17
    extern void getBitWidthImpl_clock(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:160:17
    extern void getBitWidthImpl_io_if_interface_read_addr_bits(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:184:17
    extern void getBitWidthImpl_io_if_interface_read_addr_ready(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:172:17
    extern void getBitWidthImpl_io_if_interface_read_addr_valid(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:201:17
    extern void getBitWidthImpl_io_if_interface_read_data_bits(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:235:17
    extern void getBitWidthImpl_io_if_interface_read_data_ready(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:218:17
    extern void getBitWidthImpl_io_if_interface_read_data_valid(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:85:17
    extern void getBitWidthImpl_io_inst_out(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:73:17
    extern void getBitWidthImpl_io_inst_valid_o(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:97:17
    extern void getBitWidthImpl_io_jump(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:114:17
    extern void getBitWidthImpl_io_next_pc(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:143:17
    extern void getBitWidthImpl_io_stall_in(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:131:17
    extern void getBitWidthImpl_io_stall_out(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:56:17
    extern void getBitWidthImpl_reset(int* value);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:49:17
    extern void getBitsImpl_clock(svBitVecVal* value_clock);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:165:17
    extern void getBitsImpl_io_if_interface_read_addr_bits(svBitVecVal* value_io_if_interface_read_addr_bits);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:194:17
    extern void getBitsImpl_io_if_interface_read_addr_ready(svBitVecVal* value_io_if_interface_read_addr_ready);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:177:17
    extern void getBitsImpl_io_if_interface_read_addr_valid(svBitVecVal* value_io_if_interface_read_addr_valid);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:211:17
    extern void getBitsImpl_io_if_interface_read_data_bits(svBitVecVal* value_io_if_interface_read_data_bits);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:240:17
    extern void getBitsImpl_io_if_interface_read_data_ready(svBitVecVal* value_io_if_interface_read_data_ready);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:228:17
    extern void getBitsImpl_io_if_interface_read_data_valid(svBitVecVal* value_io_if_interface_read_data_valid);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:90:17
    extern void getBitsImpl_io_inst_out(svBitVecVal* value_io_inst_out);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:78:17
    extern void getBitsImpl_io_inst_valid_o(svBitVecVal* value_io_inst_valid_o);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:107:17
    extern void getBitsImpl_io_jump(svBitVecVal* value_io_jump);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:124:17
    extern void getBitsImpl_io_next_pc(svBitVecVal* value_io_next_pc);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:153:17
    extern void getBitsImpl_io_stall_in(svBitVecVal* value_io_stall_in);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:136:17
    extern void getBitsImpl_io_stall_out(svBitVecVal* value_io_stall_out);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:66:17
    extern void getBitsImpl_reset(svBitVecVal* value_reset);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:44:17
    extern void setBitsImpl_clock(const svBitVecVal* value_clock);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:189:17
    extern void setBitsImpl_io_if_interface_read_addr_ready(const svBitVecVal* value_io_if_interface_read_addr_ready);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:206:17
    extern void setBitsImpl_io_if_interface_read_data_bits(const svBitVecVal* value_io_if_interface_read_data_bits);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:223:17
    extern void setBitsImpl_io_if_interface_read_data_valid(const svBitVecVal* value_io_if_interface_read_data_valid);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:102:17
    extern void setBitsImpl_io_jump(const svBitVecVal* value_io_jump);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:119:17
    extern void setBitsImpl_io_next_pc(const svBitVecVal* value_io_next_pc);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:148:17
    extern void setBitsImpl_io_stall_in(const svBitVecVal* value_io_stall_in);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:61:17
    extern void setBitsImpl_reset(const svBitVecVal* value_reset);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:313:17
    extern void simulation_disableTrace(int* success);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:298:17
    extern void simulation_enableTrace(int* success);
    // DPI export at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:274:17
    extern void simulation_initializeTrace(const char* traceFilePath);

    // DPI IMPORTS
    // DPI import at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:34:40
    extern void initTestBenchScope();
    // DPI import at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:268:32
    extern void run_simulation(int timesteps, int* done);
    // DPI import at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:246:31
    extern int simulation_body();
    // DPI import at /home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv:256:31
    extern int simulation_final();

#ifdef __cplusplus
}
#endif

#endif  // guard
