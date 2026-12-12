// Verilated -*- C++ -*-
// DESCRIPTION: Verilator output: Tracing implementation internals
#include "verilated_vcd_c.h"
#include "VsvsimTestbench__Syms.h"


void VsvsimTestbench___024root__trace_chg_0_sub_0(VsvsimTestbench___024root* vlSelf, VerilatedVcd::Buffer* bufp);

void VsvsimTestbench___024root__trace_chg_0(void* voidSelf, VerilatedVcd::Buffer* bufp) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root__trace_chg_0\n"); );
    // Init
    VsvsimTestbench___024root* const __restrict vlSelf VL_ATTR_UNUSED = static_cast<VsvsimTestbench___024root*>(voidSelf);
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    if (VL_UNLIKELY(!vlSymsp->__Vm_activity)) return;
    // Body
    VsvsimTestbench___024root__trace_chg_0_sub_0((&vlSymsp->TOP), bufp);
}

void VsvsimTestbench___024root__trace_chg_0_sub_0(VsvsimTestbench___024root* vlSelf, VerilatedVcd::Buffer* bufp) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root__trace_chg_0_sub_0\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    uint32_t* const oldp VL_ATTR_UNUSED = bufp->oldp(vlSymsp->__Vm_baseCode + 1);
    // Body
    if (VL_UNLIKELY(vlSelfRef.__Vm_traceActivity[0U])) {
        bufp->chgCData(oldp+0,(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT__unnamedblk3__DOT__i),2);
    }
    if (VL_UNLIKELY(vlSelfRef.__Vm_traceActivity[1U])) {
        bufp->chgIData(oldp+1,(((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill)
                                 ? vlSelfRef.svsimTestbench__DOT__dut__DOT__kill_addr
                                 : vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg)),32);
        bufp->chgBit(oldp+2,(vlSelfRef.svsimTestbench__DOT__dut__DOT__io_if_interface_read_addr_valid_0));
        bufp->chgBit(oldp+3,((1U & (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid)))));
        bufp->chgBit(oldp+4,(vlSelfRef.svsimTestbench__DOT__dut__DOT__can_issue));
        bufp->chgBit(oldp+5,(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill));
        bufp->chgIData(oldp+6,(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill_addr),32);
        bufp->chgBit(oldp+7,(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid));
        bufp->chgIData(oldp+8,(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_inst),32);
        bufp->chgIData(oldp+9,(vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg),32);
    }
    bufp->chgBit(oldp+10,(vlSelfRef.svsimTestbench__DOT__clock));
    bufp->chgBit(oldp+11,(vlSelfRef.svsimTestbench__DOT__reset));
    bufp->chgBit(oldp+12,(vlSelfRef.svsimTestbench__DOT__io_inst_valid_o));
    bufp->chgIData(oldp+13,(((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid)
                              ? vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_inst
                              : vlSelfRef.svsimTestbench__DOT__io_if_interface_read_data_bits)),32);
    bufp->chgBit(oldp+14,(vlSelfRef.svsimTestbench__DOT__io_jump));
    bufp->chgIData(oldp+15,(vlSelfRef.svsimTestbench__DOT__io_next_pc),32);
    bufp->chgBit(oldp+16,((1U & (~ (IData)(vlSelfRef.svsimTestbench__DOT__io_inst_valid_o)))));
    bufp->chgBit(oldp+17,(vlSelfRef.svsimTestbench__DOT__io_stall_in));
    bufp->chgBit(oldp+18,(vlSelfRef.svsimTestbench__DOT__io_if_interface_read_addr_ready));
    bufp->chgIData(oldp+19,(vlSelfRef.svsimTestbench__DOT__io_if_interface_read_data_bits),32);
    bufp->chgBit(oldp+20,(vlSelfRef.svsimTestbench__DOT__io_if_interface_read_data_valid));
    bufp->chgIData(oldp+21,(vlSelfRef.svsimTestbench__DOT__simulationState),32);
    bufp->chgIData(oldp+22,(vlSelfRef.svsimTestbench__DOT__traceSupported),32);
    bufp->chgBit(oldp+23,(vlSelfRef.svsimTestbench__DOT__dut__DOT__inst_take));
    bufp->chgBit(oldp+24,((1U & (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__inst_take)))));
}

void VsvsimTestbench___024root__trace_cleanup(void* voidSelf, VerilatedVcd* /*unused*/) {
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root__trace_cleanup\n"); );
    // Init
    VsvsimTestbench___024root* const __restrict vlSelf VL_ATTR_UNUSED = static_cast<VsvsimTestbench___024root*>(voidSelf);
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    // Body
    vlSymsp->__Vm_activity = false;
    vlSymsp->TOP.__Vm_traceActivity[0U] = 0U;
    vlSymsp->TOP.__Vm_traceActivity[1U] = 0U;
}
