// Verilated -*- C++ -*-
// DESCRIPTION: Verilator output: Design internal header
// See VsvsimTestbench.h for the primary calling header

#ifndef VERILATED_VSVSIMTESTBENCH___024ROOT_H_
#define VERILATED_VSVSIMTESTBENCH___024ROOT_H_  // guard

#include "verilated.h"


class VsvsimTestbench__Syms;

class alignas(VL_CACHE_LINE_BYTES) VsvsimTestbench___024root final : public VerilatedModule {
  public:

    // DESIGN SPECIFIC STATE
    CData/*0:0*/ svsimTestbench__DOT__clock;
    CData/*0:0*/ svsimTestbench__DOT__reset;
    CData/*0:0*/ svsimTestbench__DOT__io_inst_valid_o;
    CData/*0:0*/ svsimTestbench__DOT__io_jump;
    CData/*0:0*/ svsimTestbench__DOT__io_stall_in;
    CData/*0:0*/ svsimTestbench__DOT__io_if_interface_read_addr_ready;
    CData/*0:0*/ svsimTestbench__DOT__io_if_interface_read_data_valid;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__can_issue;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__kill;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__buf_valid;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__io_if_interface_read_addr_valid_0;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT___inst_available_T;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__inst_take;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_0;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_1;
    CData/*0:0*/ svsimTestbench__DOT__dut__DOT__unnamedblk1__DOT___GEN_2;
    CData/*1:0*/ svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT__unnamedblk3__DOT__i;
    CData/*0:0*/ __Vdpi_export_trigger;
    CData/*0:0*/ __VstlFirstIteration;
    CData/*0:0*/ __VicoFirstIteration;
    CData/*0:0*/ __Vtrigprevexpr___TOP__svsimTestbench__DOT__clock__0;
    CData/*0:0*/ __VactDidInit;
    CData/*0:0*/ __VactContinue;
    IData/*31:0*/ svsimTestbench__DOT__io_next_pc;
    IData/*31:0*/ svsimTestbench__DOT__io_if_interface_read_data_bits;
    IData/*31:0*/ svsimTestbench__DOT__simulationState;
    IData/*31:0*/ svsimTestbench__DOT__traceSupported;
    IData/*31:0*/ svsimTestbench__DOT__dut__DOT__kill_addr;
    IData/*31:0*/ svsimTestbench__DOT__dut__DOT__buf_inst;
    IData/*31:0*/ svsimTestbench__DOT__dut__DOT__pc__DOT__pcreg;
    IData/*31:0*/ __Vtrigprevexpr___TOP__svsimTestbench__DOT__simulationState__0;
    IData/*31:0*/ __VactIterCount;
    VlUnpacked<IData/*31:0*/, 3> svsimTestbench__DOT__dut__DOT__unnamedblk2__DOT___RANDOM;
    VlUnpacked<IData/*31:0*/, 1> svsimTestbench__DOT__dut__DOT__pc__DOT__unnamedblk1__DOT___RANDOM;
    VlUnpacked<CData/*0:0*/, 2> __Vm_traceActivity;
    VlTriggerVec<1> __VstlTriggered;
    VlTriggerVec<2> __VicoTriggered;
    VlTriggerVec<3> __VactTriggered;
    VlTriggerVec<3> __VnbaTriggered;

    // INTERNAL VARIABLES
    VsvsimTestbench__Syms* const vlSymsp;

    // CONSTRUCTORS
    VsvsimTestbench___024root(VsvsimTestbench__Syms* symsp, const char* v__name);
    ~VsvsimTestbench___024root();
    VL_UNCOPYABLE(VsvsimTestbench___024root);

    // INTERNAL METHODS
    void __Vconfigure(bool first);
};


#endif  // guard
