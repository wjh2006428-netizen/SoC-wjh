// Verilated -*- C++ -*-
// DESCRIPTION: Verilator output: Design implementation internals
// See VsvsimTestbench.h for the primary calling header

#include "VsvsimTestbench__pch.h"
#include "VsvsimTestbench__Syms.h"
#include "VsvsimTestbench___024root.h"

void VsvsimTestbench___024root____Vdpiimwrap_svsimTestbench__DOT__initTestBenchScope_TOP(const VerilatedScope* __Vscopep, const char* __Vfilenamep, IData/*31:0*/ __Vlineno);

VL_ATTR_COLD void VsvsimTestbench___024root___eval_initial__TOP(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_initial__TOP\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    IData/*31:0*/ svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0;
    svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0 = 0;
    // Body
    VsvsimTestbench___024root____Vdpiimwrap_svsimTestbench__DOT__initTestBenchScope_TOP(
                                                                                (&(vlSymsp->__Vscope_svsimTestbench)), 
                                                                                "/home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv", 0x24U);
    vlSelfRef.svsimTestbench__DOT__simulationState = 1U;
    svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0 
        = VL_RANDOM_I();
    vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM[0U] 
        = svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0;
    svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0 
        = VL_RANDOM_I();
    vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM[1U] 
        = svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0;
    svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0 
        = VL_RANDOM_I();
    vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM[2U] 
        = svsimTestbench__DOT__dut__DOT____Vlvbound_h8d9d39cd__0;
    vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT__unnamedblk3__DOT__i = 3U;
    vlSelfRef.svsimTestbench__DOT__dut__DOT__can_issue 
        = (1U & vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
           [0U]);
    vlSelfRef.svsimTestbench__DOT__dut__DOT__kill = 
        (1U & (vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
               [0U] >> 1U));
    vlSelfRef.svsimTestbench__DOT__dut__DOT__kill_addr 
        = ((0xfffffffcU & vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
            [0U]) | (3U & vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
                     [1U]));
    vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid 
        = (1U & (vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
                 [1U] >> 2U));
    vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_inst 
        = ((0xfffffff8U & vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
            [1U]) | (7U & vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM
                     [2U]));
    vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__unnamedblk1__DOT___RANDOM[0U] 
        = VL_RANDOM_I();
    vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg 
        = vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__unnamedblk1__DOT___RANDOM
        [0U];
}

void VsvsimTestbench___024root____Vdpiimwrap_svsimTestbench__DOT__simulation_final_TOP(const VerilatedScope* __Vscopep, const char* __Vfilenamep, IData/*31:0*/ __Vlineno);

VL_ATTR_COLD void VsvsimTestbench___024root___eval_final__TOP(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_final__TOP\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Body
    VsvsimTestbench___024root____Vdpiimwrap_svsimTestbench__DOT__simulation_final_TOP(
                                                                                (&(vlSymsp->__Vscope_svsimTestbench)), 
                                                                                "/home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv", 0x102U);
}

#ifdef VL_DEBUG
VL_ATTR_COLD void VsvsimTestbench___024root___dump_triggers__stl(VsvsimTestbench___024root* vlSelf);
#endif  // VL_DEBUG

VL_ATTR_COLD void VsvsimTestbench___024root___eval_triggers__stl(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_triggers__stl\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Body
    vlSelfRef.__VstlTriggered.set(0U, (IData)(vlSelfRef.__VstlFirstIteration));
#ifdef VL_DEBUG
    if (VL_UNLIKELY(vlSymsp->_vm_contextp__->debug())) {
        VsvsimTestbench___024root___dump_triggers__stl(vlSelf);
    }
#endif
}
