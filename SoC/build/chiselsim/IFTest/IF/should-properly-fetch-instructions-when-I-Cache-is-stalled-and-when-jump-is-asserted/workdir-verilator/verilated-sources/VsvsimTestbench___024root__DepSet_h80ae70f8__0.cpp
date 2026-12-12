// Verilated -*- C++ -*-
// DESCRIPTION: Verilator output: Design implementation internals
// See VsvsimTestbench.h for the primary calling header

#include "VsvsimTestbench__pch.h"
#include "VsvsimTestbench___024root.h"

void VsvsimTestbench___024root___ico_sequent__TOP__0(VsvsimTestbench___024root* vlSelf);

void VsvsimTestbench___024root___eval_ico(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_ico\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Body
    if ((2ULL & vlSelfRef.__VicoTriggered.word(0U))) {
        VsvsimTestbench___024root___ico_sequent__TOP__0(vlSelf);
    }
}

VL_INLINE_OPT void VsvsimTestbench___024root___ico_sequent__TOP__0(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___ico_sequent__TOP__0\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Body
    vlSelfRef.svsimTestbench__DOT__dut__DOT___inst_available_T 
        = ((~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid)) 
           & (IData)(vlSelfRef.svsimTestbench__DOT__io_if_interface_read_data_valid));
    vlSelfRef.svsimTestbench__DOT__io_inst_valid_o 
        = ((~ (IData)(vlSelfRef.svsimTestbench__DOT__io_jump)) 
           & ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid) 
              | ((~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill)) 
                 & (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT___inst_available_T))));
    vlSelfRef.svsimTestbench__DOT__dut__DOT__inst_take 
        = ((~ (IData)(vlSelfRef.svsimTestbench__DOT__io_stall_in)) 
           & (IData)(vlSelfRef.svsimTestbench__DOT__io_inst_valid_o));
}

void VsvsimTestbench___024root___eval_triggers__ico(VsvsimTestbench___024root* vlSelf);

bool VsvsimTestbench___024root___eval_phase__ico(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_phase__ico\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    CData/*0:0*/ __VicoExecute;
    // Body
    VsvsimTestbench___024root___eval_triggers__ico(vlSelf);
    __VicoExecute = vlSelfRef.__VicoTriggered.any();
    if (__VicoExecute) {
        VsvsimTestbench___024root___eval_ico(vlSelf);
    }
    return (__VicoExecute);
}

void VsvsimTestbench___024root___act_sequent__TOP__0(VsvsimTestbench___024root* vlSelf);

void VsvsimTestbench___024root___eval_act(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_act\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Body
    if ((2ULL & vlSelfRef.__VactTriggered.word(0U))) {
        VsvsimTestbench___024root___act_sequent__TOP__0(vlSelf);
    }
}

void VsvsimTestbench___024root___nba_sequent__TOP__0(VsvsimTestbench___024root* vlSelf);

void VsvsimTestbench___024root___eval_nba(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_nba\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Body
    if ((4ULL & vlSelfRef.__VnbaTriggered.word(0U))) {
        VsvsimTestbench___024root___nba_sequent__TOP__0(vlSelf);
        vlSelfRef.__Vm_traceActivity[1U] = 1U;
    }
    if ((5ULL & vlSelfRef.__VnbaTriggered.word(0U))) {
        VsvsimTestbench___024root___ico_sequent__TOP__0(vlSelf);
    }
}

VL_INLINE_OPT void VsvsimTestbench___024root___nba_sequent__TOP__0(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___nba_sequent__TOP__0\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    CData/*0:0*/ __Vdly__svsimTestbench__DOT__dut__DOT__can_issue;
    __Vdly__svsimTestbench__DOT__dut__DOT__can_issue = 0;
    CData/*0:0*/ __Vdly__svsimTestbench__DOT__dut__DOT__kill;
    __Vdly__svsimTestbench__DOT__dut__DOT__kill = 0;
    CData/*0:0*/ __Vdly__svsimTestbench__DOT__dut__DOT__buf_valid;
    __Vdly__svsimTestbench__DOT__dut__DOT__buf_valid = 0;
    IData/*31:0*/ __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg;
    __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg = 0;
    // Body
    __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg 
        = vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg;
    __Vdly__svsimTestbench__DOT__dut__DOT__can_issue 
        = vlSelfRef.svsimTestbench__DOT__dut__DOT__can_issue;
    __Vdly__svsimTestbench__DOT__dut__DOT__kill = vlSelfRef.svsimTestbench__DOT__dut__DOT__kill;
    __Vdly__svsimTestbench__DOT__dut__DOT__buf_valid 
        = vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid;
    if (vlSelfRef.svsimTestbench__DOT__reset) {
        __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg = 0U;
        __Vdly__svsimTestbench__DOT__dut__DOT__can_issue = 1U;
        __Vdly__svsimTestbench__DOT__dut__DOT__kill = 0U;
        vlSelfRef.svsimTestbench__DOT__dut__DOT__kill_addr = 0U;
        __Vdly__svsimTestbench__DOT__dut__DOT__buf_valid = 0U;
        vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_inst = 0U;
    } else {
        if (vlSelfRef.svsimTestbench__DOT__io_jump) {
            __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg 
                = vlSelfRef.svsimTestbench__DOT__io_next_pc;
        } else if (vlSelfRef.svsimTestbench__DOT__dut__DOT__inst_take) {
            __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg 
                = ((IData)(4U) + vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg);
        }
        vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN 
            = ((IData)(vlSelfRef.svsimTestbench__DOT__io_if_interface_read_addr_ready) 
               & (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__io_if_interface_read_addr_valid_0));
        vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_1 
            = ((IData)(vlSelfRef.svsimTestbench__DOT__io_jump) 
               | (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__inst_take));
        vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_0 
            = ((IData)(vlSelfRef.svsimTestbench__DOT__io_jump) 
               & (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid)));
        vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_2 
            = ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT___inst_available_T) 
               & (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill)));
        __Vdly__svsimTestbench__DOT__dut__DOT__can_issue 
            = ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT___inst_available_T) 
               | ((~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN)) 
                  & (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__can_issue)));
        __Vdly__svsimTestbench__DOT__dut__DOT__kill 
            = ((~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT___inst_available_T)) 
               & ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_0) 
                  | (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill)));
        if ((1U & (~ ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT___inst_available_T) 
                      | (~ ((((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_0) 
                              & (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__io_if_interface_read_addr_valid_0)) 
                             & (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN))) 
                            & (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__kill)))))))) {
            vlSelfRef.svsimTestbench__DOT__dut__DOT__kill_addr 
                = vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg;
        }
        __Vdly__svsimTestbench__DOT__dut__DOT__buf_valid 
            = ((~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_1)) 
               & ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_2) 
                  | (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid)));
        if ((1U & (~ ((IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_1) 
                      | (~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_2)))))) {
            vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_inst 
                = vlSelfRef.svsimTestbench__DOT__io_if_interface_read_data_bits;
        }
    }
    vlSelfRef.svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg 
        = __Vdly__svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg;
    vlSelfRef.svsimTestbench__DOT__dut__DOT__can_issue 
        = __Vdly__svsimTestbench__DOT__dut__DOT__can_issue;
    vlSelfRef.svsimTestbench__DOT__dut__DOT__kill = __Vdly__svsimTestbench__DOT__dut__DOT__kill;
    vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid 
        = __Vdly__svsimTestbench__DOT__dut__DOT__buf_valid;
    vlSelfRef.svsimTestbench__DOT__dut__DOT__io_if_interface_read_addr_valid_0 
        = ((~ (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__buf_valid)) 
           & (IData)(vlSelfRef.svsimTestbench__DOT__dut__DOT__can_issue));
}

void VsvsimTestbench___024root___eval_triggers__act(VsvsimTestbench___024root* vlSelf);

bool VsvsimTestbench___024root___eval_phase__act(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_phase__act\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    VlTriggerVec<3> __VpreTriggered;
    CData/*0:0*/ __VactExecute;
    // Body
    VsvsimTestbench___024root___eval_triggers__act(vlSelf);
    __VactExecute = vlSelfRef.__VactTriggered.any();
    if (__VactExecute) {
        __VpreTriggered.andNot(vlSelfRef.__VactTriggered, vlSelfRef.__VnbaTriggered);
        vlSelfRef.__VnbaTriggered.thisOr(vlSelfRef.__VactTriggered);
        VsvsimTestbench___024root___eval_act(vlSelf);
    }
    return (__VactExecute);
}

bool VsvsimTestbench___024root___eval_phase__nba(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_phase__nba\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    CData/*0:0*/ __VnbaExecute;
    // Body
    __VnbaExecute = vlSelfRef.__VnbaTriggered.any();
    if (__VnbaExecute) {
        VsvsimTestbench___024root___eval_nba(vlSelf);
        vlSelfRef.__VnbaTriggered.clear();
    }
    return (__VnbaExecute);
}

#ifdef VL_DEBUG
VL_ATTR_COLD void VsvsimTestbench___024root___dump_triggers__ico(VsvsimTestbench___024root* vlSelf);
#endif  // VL_DEBUG
#ifdef VL_DEBUG
VL_ATTR_COLD void VsvsimTestbench___024root___dump_triggers__nba(VsvsimTestbench___024root* vlSelf);
#endif  // VL_DEBUG
#ifdef VL_DEBUG
VL_ATTR_COLD void VsvsimTestbench___024root___dump_triggers__act(VsvsimTestbench___024root* vlSelf);
#endif  // VL_DEBUG

void VsvsimTestbench___024root___eval(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
    // Init
    IData/*31:0*/ __VicoIterCount;
    CData/*0:0*/ __VicoContinue;
    IData/*31:0*/ __VnbaIterCount;
    CData/*0:0*/ __VnbaContinue;
    // Body
    __VicoIterCount = 0U;
    vlSelfRef.__VicoFirstIteration = 1U;
    __VicoContinue = 1U;
    while (__VicoContinue) {
        if (VL_UNLIKELY((0x64U < __VicoIterCount))) {
#ifdef VL_DEBUG
            VsvsimTestbench___024root___dump_triggers__ico(vlSelf);
#endif
            VL_FATAL_MT("/home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv", 1, "", "Input combinational region did not converge.");
        }
        __VicoIterCount = ((IData)(1U) + __VicoIterCount);
        __VicoContinue = 0U;
        if (VsvsimTestbench___024root___eval_phase__ico(vlSelf)) {
            __VicoContinue = 1U;
        }
        vlSelfRef.__VicoFirstIteration = 0U;
    }
    __VnbaIterCount = 0U;
    __VnbaContinue = 1U;
    while (__VnbaContinue) {
        if (VL_UNLIKELY((0x64U < __VnbaIterCount))) {
#ifdef VL_DEBUG
            VsvsimTestbench___024root___dump_triggers__nba(vlSelf);
#endif
            VL_FATAL_MT("/home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv", 1, "", "NBA region did not converge.");
        }
        __VnbaIterCount = ((IData)(1U) + __VnbaIterCount);
        __VnbaContinue = 0U;
        vlSelfRef.__VactIterCount = 0U;
        vlSelfRef.__VactContinue = 1U;
        while (vlSelfRef.__VactContinue) {
            if (VL_UNLIKELY((0x64U < vlSelfRef.__VactIterCount))) {
#ifdef VL_DEBUG
                VsvsimTestbench___024root___dump_triggers__act(vlSelf);
#endif
                VL_FATAL_MT("/home/wjh_mamaa/digital-ic-proj/ysyx_learning/SoC/build/chiselsim/IFTest/IF/should-properly-fetch-instructions-when-I-Cache-is-stalled-and-when-jump-is-asserted/workdir-verilator/../generated-sources/testbench.sv", 1, "", "Active region did not converge.");
            }
            vlSelfRef.__VactIterCount = ((IData)(1U) 
                                         + vlSelfRef.__VactIterCount);
            vlSelfRef.__VactContinue = 0U;
            if (VsvsimTestbench___024root___eval_phase__act(vlSelf)) {
                vlSelfRef.__VactContinue = 1U;
            }
        }
        if (VsvsimTestbench___024root___eval_phase__nba(vlSelf)) {
            __VnbaContinue = 1U;
        }
    }
}

#ifdef VL_DEBUG
void VsvsimTestbench___024root___eval_debug_assertions(VsvsimTestbench___024root* vlSelf) {
    (void)vlSelf;  // Prevent unused variable warning
    VsvsimTestbench__Syms* const __restrict vlSymsp VL_ATTR_UNUSED = vlSelf->vlSymsp;
    VL_DEBUG_IF(VL_DBG_MSGF("+    VsvsimTestbench___024root___eval_debug_assertions\n"); );
    auto& vlSelfRef = std::ref(*vlSelf).get();
}
#endif  // VL_DEBUG
