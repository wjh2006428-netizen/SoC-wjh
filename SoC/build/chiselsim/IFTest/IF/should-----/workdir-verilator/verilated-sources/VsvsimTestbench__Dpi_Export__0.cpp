// Verilated -*- C++ -*-
// DESCRIPTION: Verilator output: Implementation of DPI export functions.
//
#include "VsvsimTestbench.h"
#include "VsvsimTestbench__Syms.h"
#include "verilated_dpi.h"


void VsvsimTestbench::getBitWidthImpl_clock(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_clock\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_clock");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_clock_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_clock_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_clock(const svBitVecVal* value_clock) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_clock\n"); );
    // Init
    CData/*0:0*/ value_clock__Vcvt;
    value_clock__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_clock");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_clock_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_clock_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_clock__Vcvt = (1U & VL_SET_I_SVBV(value_clock));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_clock__Vcvt);
}

void VsvsimTestbench::getBitsImpl_clock(svBitVecVal* value_clock) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_clock\n"); );
    // Init
    CData/*0:0*/ value_clock__Vcvt;
    value_clock__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_clock");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_clock_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_clock_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_clock__Vcvt);
    for (size_t value_clock__Vidx = 0; value_clock__Vidx < 1; ++value_clock__Vidx) VL_SET_SVBV_I(1, value_clock + 1 * value_clock__Vidx, value_clock__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_reset(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_reset\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_reset");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_reset_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_reset_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_reset(const svBitVecVal* value_reset) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_reset\n"); );
    // Init
    CData/*0:0*/ value_reset__Vcvt;
    value_reset__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_reset");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_reset_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_reset_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_reset__Vcvt = (1U & VL_SET_I_SVBV(value_reset));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_reset__Vcvt);
}

void VsvsimTestbench::getBitsImpl_reset(svBitVecVal* value_reset) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_reset\n"); );
    // Init
    CData/*0:0*/ value_reset__Vcvt;
    value_reset__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_reset");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_reset_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_reset_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_reset__Vcvt);
    for (size_t value_reset__Vidx = 0; value_reset__Vidx < 1; ++value_reset__Vidx) VL_SET_SVBV_I(1, value_reset + 1 * value_reset__Vidx, value_reset__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_inst_valid_o(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_inst_valid_o\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_inst_valid_o");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_inst_valid_o_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_inst_valid_o_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::getBitsImpl_io_inst_valid_o(svBitVecVal* value_io_inst_valid_o) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_inst_valid_o\n"); );
    // Init
    CData/*0:0*/ value_io_inst_valid_o__Vcvt;
    value_io_inst_valid_o__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_inst_valid_o");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_inst_valid_o_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_inst_valid_o_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_inst_valid_o__Vcvt);
    for (size_t value_io_inst_valid_o__Vidx = 0; value_io_inst_valid_o__Vidx < 1; ++value_io_inst_valid_o__Vidx) VL_SET_SVBV_I(1, value_io_inst_valid_o + 1 * value_io_inst_valid_o__Vidx, value_io_inst_valid_o__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_inst_out(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_inst_out\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_inst_out");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_inst_out_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_inst_out_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::getBitsImpl_io_inst_out(svBitVecVal* value_io_inst_out) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_inst_out\n"); );
    // Init
    IData/*31:0*/ value_io_inst_out__Vcvt;
    value_io_inst_out__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_inst_out");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_inst_out_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_inst_out_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_inst_out__Vcvt);
    for (size_t value_io_inst_out__Vidx = 0; value_io_inst_out__Vidx < 1; ++value_io_inst_out__Vidx) VL_SET_SVBV_I(32, value_io_inst_out + 1 * value_io_inst_out__Vidx, value_io_inst_out__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_jump(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_jump\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_jump");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_jump_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_jump_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_io_jump(const svBitVecVal* value_io_jump) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_io_jump\n"); );
    // Init
    CData/*0:0*/ value_io_jump__Vcvt;
    value_io_jump__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_io_jump");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_io_jump_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_io_jump_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_io_jump__Vcvt = (1U & VL_SET_I_SVBV(value_io_jump));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_jump__Vcvt);
}

void VsvsimTestbench::getBitsImpl_io_jump(svBitVecVal* value_io_jump) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_jump\n"); );
    // Init
    CData/*0:0*/ value_io_jump__Vcvt;
    value_io_jump__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_jump");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_jump_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_jump_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_jump__Vcvt);
    for (size_t value_io_jump__Vidx = 0; value_io_jump__Vidx < 1; ++value_io_jump__Vidx) VL_SET_SVBV_I(1, value_io_jump + 1 * value_io_jump__Vidx, value_io_jump__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_next_pc(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_next_pc\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_next_pc");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_next_pc_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_next_pc_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_io_next_pc(const svBitVecVal* value_io_next_pc) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_io_next_pc\n"); );
    // Init
    IData/*31:0*/ value_io_next_pc__Vcvt;
    value_io_next_pc__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_io_next_pc");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_io_next_pc_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_io_next_pc_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_io_next_pc__Vcvt = VL_SET_I_SVBV(value_io_next_pc);
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_next_pc__Vcvt);
}

void VsvsimTestbench::getBitsImpl_io_next_pc(svBitVecVal* value_io_next_pc) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_next_pc\n"); );
    // Init
    IData/*31:0*/ value_io_next_pc__Vcvt;
    value_io_next_pc__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_next_pc");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_next_pc_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_next_pc_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_next_pc__Vcvt);
    for (size_t value_io_next_pc__Vidx = 0; value_io_next_pc__Vidx < 1; ++value_io_next_pc__Vidx) VL_SET_SVBV_I(32, value_io_next_pc + 1 * value_io_next_pc__Vidx, value_io_next_pc__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_stall_out(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_stall_out\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_stall_out");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_stall_out_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_stall_out_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::getBitsImpl_io_stall_out(svBitVecVal* value_io_stall_out) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_stall_out\n"); );
    // Init
    CData/*0:0*/ value_io_stall_out__Vcvt;
    value_io_stall_out__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_stall_out");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_stall_out_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_stall_out_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_stall_out__Vcvt);
    for (size_t value_io_stall_out__Vidx = 0; value_io_stall_out__Vidx < 1; ++value_io_stall_out__Vidx) VL_SET_SVBV_I(1, value_io_stall_out + 1 * value_io_stall_out__Vidx, value_io_stall_out__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_stall_in(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_stall_in\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_stall_in");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_stall_in_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_stall_in_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_io_stall_in(const svBitVecVal* value_io_stall_in) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_io_stall_in\n"); );
    // Init
    CData/*0:0*/ value_io_stall_in__Vcvt;
    value_io_stall_in__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_io_stall_in");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_io_stall_in_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_io_stall_in_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_io_stall_in__Vcvt = (1U & VL_SET_I_SVBV(value_io_stall_in));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_stall_in__Vcvt);
}

void VsvsimTestbench::getBitsImpl_io_stall_in(svBitVecVal* value_io_stall_in) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_stall_in\n"); );
    // Init
    CData/*0:0*/ value_io_stall_in__Vcvt;
    value_io_stall_in__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_stall_in");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_stall_in_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_stall_in_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_stall_in__Vcvt);
    for (size_t value_io_stall_in__Vidx = 0; value_io_stall_in__Vidx < 1; ++value_io_stall_in__Vidx) VL_SET_SVBV_I(1, value_io_stall_in + 1 * value_io_stall_in__Vidx, value_io_stall_in__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_if_interface_read_addr_bits(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_if_interface_read_addr_bits\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_if_interface_read_addr_bits");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_addr_bits_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_addr_bits_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::getBitsImpl_io_if_interface_read_addr_bits(svBitVecVal* value_io_if_interface_read_addr_bits) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_if_interface_read_addr_bits\n"); );
    // Init
    IData/*31:0*/ value_io_if_interface_read_addr_bits__Vcvt;
    value_io_if_interface_read_addr_bits__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_if_interface_read_addr_bits");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_addr_bits_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_addr_bits_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_addr_bits__Vcvt);
    for (size_t value_io_if_interface_read_addr_bits__Vidx = 0; value_io_if_interface_read_addr_bits__Vidx < 1; ++value_io_if_interface_read_addr_bits__Vidx) VL_SET_SVBV_I(32, value_io_if_interface_read_addr_bits + 1 * value_io_if_interface_read_addr_bits__Vidx, value_io_if_interface_read_addr_bits__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_if_interface_read_addr_valid(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_if_interface_read_addr_valid\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_if_interface_read_addr_valid");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_addr_valid_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_addr_valid_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::getBitsImpl_io_if_interface_read_addr_valid(svBitVecVal* value_io_if_interface_read_addr_valid) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_if_interface_read_addr_valid\n"); );
    // Init
    CData/*0:0*/ value_io_if_interface_read_addr_valid__Vcvt;
    value_io_if_interface_read_addr_valid__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_if_interface_read_addr_valid");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_addr_valid_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_addr_valid_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_addr_valid__Vcvt);
    for (size_t value_io_if_interface_read_addr_valid__Vidx = 0; value_io_if_interface_read_addr_valid__Vidx < 1; ++value_io_if_interface_read_addr_valid__Vidx) VL_SET_SVBV_I(1, value_io_if_interface_read_addr_valid + 1 * value_io_if_interface_read_addr_valid__Vidx, value_io_if_interface_read_addr_valid__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_if_interface_read_addr_ready(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_if_interface_read_addr_ready\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_if_interface_read_addr_ready");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_addr_ready_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_addr_ready_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_io_if_interface_read_addr_ready(const svBitVecVal* value_io_if_interface_read_addr_ready) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_io_if_interface_read_addr_ready\n"); );
    // Init
    CData/*0:0*/ value_io_if_interface_read_addr_ready__Vcvt;
    value_io_if_interface_read_addr_ready__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_io_if_interface_read_addr_ready");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_io_if_interface_read_addr_ready_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_io_if_interface_read_addr_ready_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_io_if_interface_read_addr_ready__Vcvt = (1U 
                                                   & VL_SET_I_SVBV(value_io_if_interface_read_addr_ready));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_addr_ready__Vcvt);
}

void VsvsimTestbench::getBitsImpl_io_if_interface_read_addr_ready(svBitVecVal* value_io_if_interface_read_addr_ready) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_if_interface_read_addr_ready\n"); );
    // Init
    CData/*0:0*/ value_io_if_interface_read_addr_ready__Vcvt;
    value_io_if_interface_read_addr_ready__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_if_interface_read_addr_ready");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_addr_ready_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_addr_ready_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_addr_ready__Vcvt);
    for (size_t value_io_if_interface_read_addr_ready__Vidx = 0; value_io_if_interface_read_addr_ready__Vidx < 1; ++value_io_if_interface_read_addr_ready__Vidx) VL_SET_SVBV_I(1, value_io_if_interface_read_addr_ready + 1 * value_io_if_interface_read_addr_ready__Vidx, value_io_if_interface_read_addr_ready__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_if_interface_read_data_bits(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_if_interface_read_data_bits\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_if_interface_read_data_bits");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_data_bits_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_data_bits_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_io_if_interface_read_data_bits(const svBitVecVal* value_io_if_interface_read_data_bits) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_io_if_interface_read_data_bits\n"); );
    // Init
    IData/*31:0*/ value_io_if_interface_read_data_bits__Vcvt;
    value_io_if_interface_read_data_bits__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_io_if_interface_read_data_bits");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_io_if_interface_read_data_bits_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_io_if_interface_read_data_bits_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_io_if_interface_read_data_bits__Vcvt = VL_SET_I_SVBV(value_io_if_interface_read_data_bits);
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_data_bits__Vcvt);
}

void VsvsimTestbench::getBitsImpl_io_if_interface_read_data_bits(svBitVecVal* value_io_if_interface_read_data_bits) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_if_interface_read_data_bits\n"); );
    // Init
    IData/*31:0*/ value_io_if_interface_read_data_bits__Vcvt;
    value_io_if_interface_read_data_bits__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_if_interface_read_data_bits");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_data_bits_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_data_bits_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_data_bits__Vcvt);
    for (size_t value_io_if_interface_read_data_bits__Vidx = 0; value_io_if_interface_read_data_bits__Vidx < 1; ++value_io_if_interface_read_data_bits__Vidx) VL_SET_SVBV_I(32, value_io_if_interface_read_data_bits + 1 * value_io_if_interface_read_data_bits__Vidx, value_io_if_interface_read_data_bits__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_if_interface_read_data_valid(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_if_interface_read_data_valid\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_if_interface_read_data_valid");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_data_valid_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_data_valid_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::setBitsImpl_io_if_interface_read_data_valid(const svBitVecVal* value_io_if_interface_read_data_valid) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::setBitsImpl_io_if_interface_read_data_valid\n"); );
    // Init
    CData/*0:0*/ value_io_if_interface_read_data_valid__Vcvt;
    value_io_if_interface_read_data_valid__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("setBitsImpl_io_if_interface_read_data_valid");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_setBitsImpl_io_if_interface_read_data_valid_t __Vcb = (VsvsimTestbench__Vcb_setBitsImpl_io_if_interface_read_data_valid_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    value_io_if_interface_read_data_valid__Vcvt = (1U 
                                                   & VL_SET_I_SVBV(value_io_if_interface_read_data_valid));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_data_valid__Vcvt);
}

void VsvsimTestbench::getBitsImpl_io_if_interface_read_data_valid(svBitVecVal* value_io_if_interface_read_data_valid) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_if_interface_read_data_valid\n"); );
    // Init
    CData/*0:0*/ value_io_if_interface_read_data_valid__Vcvt;
    value_io_if_interface_read_data_valid__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_if_interface_read_data_valid");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_data_valid_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_data_valid_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_data_valid__Vcvt);
    for (size_t value_io_if_interface_read_data_valid__Vidx = 0; value_io_if_interface_read_data_valid__Vidx < 1; ++value_io_if_interface_read_data_valid__Vidx) VL_SET_SVBV_I(1, value_io_if_interface_read_data_valid + 1 * value_io_if_interface_read_data_valid__Vidx, value_io_if_interface_read_data_valid__Vcvt);
}

void VsvsimTestbench::getBitWidthImpl_io_if_interface_read_data_ready(int* value) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitWidthImpl_io_if_interface_read_data_ready\n"); );
    // Init
    IData/*31:0*/ value__Vcvt;
    value__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitWidthImpl_io_if_interface_read_data_ready");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_data_ready_t __Vcb = (VsvsimTestbench__Vcb_getBitWidthImpl_io_if_interface_read_data_ready_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value__Vcvt);
    for (size_t value__Vidx = 0; value__Vidx < 1; ++value__Vidx) *value = value__Vcvt;
}

void VsvsimTestbench::getBitsImpl_io_if_interface_read_data_ready(svBitVecVal* value_io_if_interface_read_data_ready) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::getBitsImpl_io_if_interface_read_data_ready\n"); );
    // Init
    CData/*0:0*/ value_io_if_interface_read_data_ready__Vcvt;
    value_io_if_interface_read_data_ready__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("getBitsImpl_io_if_interface_read_data_ready");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_data_ready_t __Vcb = (VsvsimTestbench__Vcb_getBitsImpl_io_if_interface_read_data_ready_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), value_io_if_interface_read_data_ready__Vcvt);
    for (size_t value_io_if_interface_read_data_ready__Vidx = 0; value_io_if_interface_read_data_ready__Vidx < 1; ++value_io_if_interface_read_data_ready__Vidx) VL_SET_SVBV_I(1, value_io_if_interface_read_data_ready + 1 * value_io_if_interface_read_data_ready__Vidx, value_io_if_interface_read_data_ready__Vcvt);
}

void VsvsimTestbench::simulation_initializeTrace(const char* traceFilePath) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::simulation_initializeTrace\n"); );
    // Init
    static thread_local std::string traceFilePath__Vcvt;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("simulation_initializeTrace");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_simulation_initializeTrace_t __Vcb = (VsvsimTestbench__Vcb_simulation_initializeTrace_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    traceFilePath__Vcvt = VL_CVT_N_CSTR(traceFilePath);
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), traceFilePath__Vcvt);
}

void VsvsimTestbench::simulation_enableTrace(int* success) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::simulation_enableTrace\n"); );
    // Init
    IData/*31:0*/ success__Vcvt;
    success__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("simulation_enableTrace");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_simulation_enableTrace_t __Vcb = (VsvsimTestbench__Vcb_simulation_enableTrace_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), success__Vcvt);
    for (size_t success__Vidx = 0; success__Vidx < 1; ++success__Vidx) *success = success__Vcvt;
}

void VsvsimTestbench::simulation_disableTrace(int* success) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root::simulation_disableTrace\n"); );
    // Init
    IData/*31:0*/ success__Vcvt;
    success__Vcvt = 0;
    // Body
    static int __Vfuncnum = -1;
    if (VL_UNLIKELY(__Vfuncnum == -1)) __Vfuncnum = Verilated::exportFuncNum("simulation_disableTrace");
    const VerilatedScope* __Vscopep = Verilated::dpiScope();
    VsvsimTestbench__Vcb_simulation_disableTrace_t __Vcb = (VsvsimTestbench__Vcb_simulation_disableTrace_t)(VerilatedScope::exportFind(__Vscopep, __Vfuncnum));
    (*__Vcb)((VsvsimTestbench__Syms*)(__Vscopep->symsp()), success__Vcvt);
    for (size_t success__Vidx = 0; success__Vidx < 1; ++success__Vidx) *success = success__Vcvt;
}
