module svsimTestbench;
  reg  [$bits(dut.clock)-1:0] clock = '0;
  reg  [$bits(dut.reset)-1:0] reset = '0;
  wire [$bits(dut.io_inst_valid_o)-1:0] io_inst_valid_o;
  wire [$bits(dut.io_inst_out)-1:0] io_inst_out;
  reg  [$bits(dut.io_jump)-1:0] io_jump = '0;
  reg  [$bits(dut.io_next_pc)-1:0] io_next_pc = '0;
  wire [$bits(dut.io_stall_out)-1:0] io_stall_out;
  reg  [$bits(dut.io_stall_in)-1:0] io_stall_in = '0;
  wire [$bits(dut.io_if_interface_read_addr_bits)-1:0] io_if_interface_read_addr_bits;
  wire [$bits(dut.io_if_interface_read_addr_valid)-1:0] io_if_interface_read_addr_valid;
  reg  [$bits(dut.io_if_interface_read_addr_ready)-1:0] io_if_interface_read_addr_ready = '0;
  reg  [$bits(dut.io_if_interface_read_data_bits)-1:0] io_if_interface_read_data_bits = '0;
  reg  [$bits(dut.io_if_interface_read_data_valid)-1:0] io_if_interface_read_data_valid = '0;
  wire [$bits(dut.io_if_interface_read_data_ready)-1:0] io_if_interface_read_data_ready;

IF dut (
    .clock(clock),
    .reset(reset),
    .io_inst_valid_o(io_inst_valid_o),
    .io_inst_out(io_inst_out),
    .io_jump(io_jump),
    .io_next_pc(io_next_pc),
    .io_stall_out(io_stall_out),
    .io_stall_in(io_stall_in),
    .io_if_interface_read_addr_bits(io_if_interface_read_addr_bits),
    .io_if_interface_read_addr_valid(io_if_interface_read_addr_valid),
    .io_if_interface_read_addr_ready(io_if_interface_read_addr_ready),
    .io_if_interface_read_data_bits(io_if_interface_read_data_bits),
    .io_if_interface_read_data_valid(io_if_interface_read_data_valid),
    .io_if_interface_read_data_ready(io_if_interface_read_data_ready)
);

  import "DPI-C" context function void initTestBenchScope();
  initial
    initTestBenchScope();
  // Port 0: clock
  export "DPI-C" function getBitWidthImpl_clock;
  function void getBitWidthImpl_clock;
    output int value;
    value = $bits(dut.clock);
  endfunction
  export "DPI-C" function setBitsImpl_clock;
  function void setBitsImpl_clock;
    input bit [$bits(dut.clock)-1:0] value_clock;
    clock = value_clock;
  endfunction
  export "DPI-C" function getBitsImpl_clock;
  function void getBitsImpl_clock;
    output bit [$bits(dut.clock)-1:0] value_clock;
    value_clock = clock;
  endfunction

  // Port 1: reset
  export "DPI-C" function getBitWidthImpl_reset;
  function void getBitWidthImpl_reset;
    output int value;
    value = $bits(dut.reset);
  endfunction
  export "DPI-C" function setBitsImpl_reset;
  function void setBitsImpl_reset;
    input bit [$bits(dut.reset)-1:0] value_reset;
    reset = value_reset;
  endfunction
  export "DPI-C" function getBitsImpl_reset;
  function void getBitsImpl_reset;
    output bit [$bits(dut.reset)-1:0] value_reset;
    value_reset = reset;
  endfunction

  // Port 2: io_inst_valid_o
  export "DPI-C" function getBitWidthImpl_io_inst_valid_o;
  function void getBitWidthImpl_io_inst_valid_o;
    output int value;
    value = $bits(dut.io_inst_valid_o);
  endfunction
  export "DPI-C" function getBitsImpl_io_inst_valid_o;
  function void getBitsImpl_io_inst_valid_o;
    output bit [$bits(dut.io_inst_valid_o)-1:0] value_io_inst_valid_o;
    value_io_inst_valid_o = io_inst_valid_o;
  endfunction

  // Port 3: io_inst_out
  export "DPI-C" function getBitWidthImpl_io_inst_out;
  function void getBitWidthImpl_io_inst_out;
    output int value;
    value = $bits(dut.io_inst_out);
  endfunction
  export "DPI-C" function getBitsImpl_io_inst_out;
  function void getBitsImpl_io_inst_out;
    output bit [$bits(dut.io_inst_out)-1:0] value_io_inst_out;
    value_io_inst_out = io_inst_out;
  endfunction

  // Port 4: io_jump
  export "DPI-C" function getBitWidthImpl_io_jump;
  function void getBitWidthImpl_io_jump;
    output int value;
    value = $bits(dut.io_jump);
  endfunction
  export "DPI-C" function setBitsImpl_io_jump;
  function void setBitsImpl_io_jump;
    input bit [$bits(dut.io_jump)-1:0] value_io_jump;
    io_jump = value_io_jump;
  endfunction
  export "DPI-C" function getBitsImpl_io_jump;
  function void getBitsImpl_io_jump;
    output bit [$bits(dut.io_jump)-1:0] value_io_jump;
    value_io_jump = io_jump;
  endfunction

  // Port 5: io_next_pc
  export "DPI-C" function getBitWidthImpl_io_next_pc;
  function void getBitWidthImpl_io_next_pc;
    output int value;
    value = $bits(dut.io_next_pc);
  endfunction
  export "DPI-C" function setBitsImpl_io_next_pc;
  function void setBitsImpl_io_next_pc;
    input bit [$bits(dut.io_next_pc)-1:0] value_io_next_pc;
    io_next_pc = value_io_next_pc;
  endfunction
  export "DPI-C" function getBitsImpl_io_next_pc;
  function void getBitsImpl_io_next_pc;
    output bit [$bits(dut.io_next_pc)-1:0] value_io_next_pc;
    value_io_next_pc = io_next_pc;
  endfunction

  // Port 6: io_stall_out
  export "DPI-C" function getBitWidthImpl_io_stall_out;
  function void getBitWidthImpl_io_stall_out;
    output int value;
    value = $bits(dut.io_stall_out);
  endfunction
  export "DPI-C" function getBitsImpl_io_stall_out;
  function void getBitsImpl_io_stall_out;
    output bit [$bits(dut.io_stall_out)-1:0] value_io_stall_out;
    value_io_stall_out = io_stall_out;
  endfunction

  // Port 7: io_stall_in
  export "DPI-C" function getBitWidthImpl_io_stall_in;
  function void getBitWidthImpl_io_stall_in;
    output int value;
    value = $bits(dut.io_stall_in);
  endfunction
  export "DPI-C" function setBitsImpl_io_stall_in;
  function void setBitsImpl_io_stall_in;
    input bit [$bits(dut.io_stall_in)-1:0] value_io_stall_in;
    io_stall_in = value_io_stall_in;
  endfunction
  export "DPI-C" function getBitsImpl_io_stall_in;
  function void getBitsImpl_io_stall_in;
    output bit [$bits(dut.io_stall_in)-1:0] value_io_stall_in;
    value_io_stall_in = io_stall_in;
  endfunction

  // Port 8: io_if_interface_read_addr_bits
  export "DPI-C" function getBitWidthImpl_io_if_interface_read_addr_bits;
  function void getBitWidthImpl_io_if_interface_read_addr_bits;
    output int value;
    value = $bits(dut.io_if_interface_read_addr_bits);
  endfunction
  export "DPI-C" function getBitsImpl_io_if_interface_read_addr_bits;
  function void getBitsImpl_io_if_interface_read_addr_bits;
    output bit [$bits(dut.io_if_interface_read_addr_bits)-1:0] value_io_if_interface_read_addr_bits;
    value_io_if_interface_read_addr_bits = io_if_interface_read_addr_bits;
  endfunction

  // Port 9: io_if_interface_read_addr_valid
  export "DPI-C" function getBitWidthImpl_io_if_interface_read_addr_valid;
  function void getBitWidthImpl_io_if_interface_read_addr_valid;
    output int value;
    value = $bits(dut.io_if_interface_read_addr_valid);
  endfunction
  export "DPI-C" function getBitsImpl_io_if_interface_read_addr_valid;
  function void getBitsImpl_io_if_interface_read_addr_valid;
    output bit [$bits(dut.io_if_interface_read_addr_valid)-1:0] value_io_if_interface_read_addr_valid;
    value_io_if_interface_read_addr_valid = io_if_interface_read_addr_valid;
  endfunction

  // Port a: io_if_interface_read_addr_ready
  export "DPI-C" function getBitWidthImpl_io_if_interface_read_addr_ready;
  function void getBitWidthImpl_io_if_interface_read_addr_ready;
    output int value;
    value = $bits(dut.io_if_interface_read_addr_ready);
  endfunction
  export "DPI-C" function setBitsImpl_io_if_interface_read_addr_ready;
  function void setBitsImpl_io_if_interface_read_addr_ready;
    input bit [$bits(dut.io_if_interface_read_addr_ready)-1:0] value_io_if_interface_read_addr_ready;
    io_if_interface_read_addr_ready = value_io_if_interface_read_addr_ready;
  endfunction
  export "DPI-C" function getBitsImpl_io_if_interface_read_addr_ready;
  function void getBitsImpl_io_if_interface_read_addr_ready;
    output bit [$bits(dut.io_if_interface_read_addr_ready)-1:0] value_io_if_interface_read_addr_ready;
    value_io_if_interface_read_addr_ready = io_if_interface_read_addr_ready;
  endfunction

  // Port b: io_if_interface_read_data_bits
  export "DPI-C" function getBitWidthImpl_io_if_interface_read_data_bits;
  function void getBitWidthImpl_io_if_interface_read_data_bits;
    output int value;
    value = $bits(dut.io_if_interface_read_data_bits);
  endfunction
  export "DPI-C" function setBitsImpl_io_if_interface_read_data_bits;
  function void setBitsImpl_io_if_interface_read_data_bits;
    input bit [$bits(dut.io_if_interface_read_data_bits)-1:0] value_io_if_interface_read_data_bits;
    io_if_interface_read_data_bits = value_io_if_interface_read_data_bits;
  endfunction
  export "DPI-C" function getBitsImpl_io_if_interface_read_data_bits;
  function void getBitsImpl_io_if_interface_read_data_bits;
    output bit [$bits(dut.io_if_interface_read_data_bits)-1:0] value_io_if_interface_read_data_bits;
    value_io_if_interface_read_data_bits = io_if_interface_read_data_bits;
  endfunction

  // Port c: io_if_interface_read_data_valid
  export "DPI-C" function getBitWidthImpl_io_if_interface_read_data_valid;
  function void getBitWidthImpl_io_if_interface_read_data_valid;
    output int value;
    value = $bits(dut.io_if_interface_read_data_valid);
  endfunction
  export "DPI-C" function setBitsImpl_io_if_interface_read_data_valid;
  function void setBitsImpl_io_if_interface_read_data_valid;
    input bit [$bits(dut.io_if_interface_read_data_valid)-1:0] value_io_if_interface_read_data_valid;
    io_if_interface_read_data_valid = value_io_if_interface_read_data_valid;
  endfunction
  export "DPI-C" function getBitsImpl_io_if_interface_read_data_valid;
  function void getBitsImpl_io_if_interface_read_data_valid;
    output bit [$bits(dut.io_if_interface_read_data_valid)-1:0] value_io_if_interface_read_data_valid;
    value_io_if_interface_read_data_valid = io_if_interface_read_data_valid;
  endfunction

  // Port d: io_if_interface_read_data_ready
  export "DPI-C" function getBitWidthImpl_io_if_interface_read_data_ready;
  function void getBitWidthImpl_io_if_interface_read_data_ready;
    output int value;
    value = $bits(dut.io_if_interface_read_data_ready);
  endfunction
  export "DPI-C" function getBitsImpl_io_if_interface_read_data_ready;
  function void getBitsImpl_io_if_interface_read_data_ready;
    output bit [$bits(dut.io_if_interface_read_data_ready)-1:0] value_io_if_interface_read_data_ready;
    value_io_if_interface_read_data_ready = io_if_interface_read_data_ready;
  endfunction

  // Simulation
  import "DPI-C" context task simulation_body();
  enum {INIT, RUN, DONE} simulationState = INIT;
  initial
    simulationState = RUN;
  always @(simulationState) begin
    if (simulationState == RUN) begin
      simulation_body();
      simulationState = DONE;
    end
  end
  import "DPI-C" context task simulation_final();
  final
    simulation_final();
  `ifdef SVSIM_BACKEND_SUPPORTS_DELAY_IN_PUBLIC_FUNCTIONS
  export "DPI-C" task run_simulation;
  task run_simulation;
    input int timesteps;
    output int finish;
    #(timesteps*0.1);
    finish = 0;
  endtask
  `else
  import "DPI-C" function void run_simulation(input int timesteps, output int done);
  `endif

  // Tracing
  int traceSupported = 0;
  export "DPI-C" function simulation_initializeTrace;
  function void simulation_initializeTrace;
    input string traceFilePath;
    `ifdef SVSIM_ENABLE_FST_TRACING_SUPPORT
      $dumpfile({traceFilePath,".fst"});
      $dumpvars(0, dut);
      traceSupported = 1;
    `elsif SVSIM_ENABLE_VCD_TRACING_SUPPORT
      $dumpfile({traceFilePath,".vcd"});
      $dumpvars(0, dut);
      traceSupported = 1;
    `endif
    `ifdef SVSIM_ENABLE_VPD_TRACING_SUPPORT
      $vcdplusfile({traceFilePath,".vpd"});
      $dumpvars(0, dut);
      $vcdpluson(0, dut);
      traceSupported = 1;
    `endif
    `ifdef SVSIM_ENABLE_FSDB_TRACING_SUPPORT
      $fsdbDumpfile({traceFilePath,".fsdb"});
      $fsdbDumpvars(0, dut, "+all");
      traceSupported = 1;
    `endif
  endfunction
  export "DPI-C" function simulation_enableTrace;
  function void simulation_enableTrace;
    output int success;
    success = traceSupported;
    `ifdef SVSIM_ENABLE_VCD_TRACING_SUPPORT
    $dumpon;
    `elsif SVSIM_ENABLE_FST_TRACING_SUPPORT
    $dumpon;
    `elsif SVSIM_ENABLE_VPD_TRACING_SUPPORT
    $dumpon;
    `endif
    `ifdef SVSIM_ENABLE_FSDB_TRACING_SUPPORT
    $fsdbDumpon;
    `endif
  endfunction
  export "DPI-C" function simulation_disableTrace;
  function void simulation_disableTrace;
    output int success;
    success = traceSupported;
    `ifdef SVSIM_ENABLE_VCD_TRACING_SUPPORT
    $dumpoff;
    `elsif SVSIM_ENABLE_FST_TRACING_SUPPORT
    $dumpoff;
    `elsif SVSIM_ENABLE_VPD_TRACING_SUPPORT
    $dumpoff;
    `endif
    `ifdef SVSIM_ENABLE_FSDB_TRACING_SUPPORT
    $fsdbDumpoff;
    `endif
  endfunction

endmodule
