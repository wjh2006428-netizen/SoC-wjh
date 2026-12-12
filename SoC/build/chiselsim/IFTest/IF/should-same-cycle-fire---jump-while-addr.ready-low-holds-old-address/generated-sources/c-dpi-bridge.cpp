#include <stdint.h>

#ifdef SVSIM_ENABLE_VERILATOR_SUPPORT
#include "verilated-sources/VsvsimTestbench__Dpi.h"
#endif
#ifdef SVSIM_ENABLE_VCS_SUPPORT
#include "vc_hdrs.h"
#endif

extern "C" {
 svScope setScopeToTestBench();
void getBitWidth_clock(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_clock(result);
           svSetScope(prev);
        }
void getBits_clock(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_clock(result);
           svSetScope(prev);
        }
void setBits_clock(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_clock(data);
           svSetScope(prev);
        }
void getBitWidth_reset(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_reset(result);
           svSetScope(prev);
        }
void getBits_reset(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_reset(result);
           svSetScope(prev);
        }
void setBits_reset(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_reset(data);
           svSetScope(prev);
        }
void getBitWidth_io_inst_valid_o(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_inst_valid_o(result);
           svSetScope(prev);
        }
void getBits_io_inst_valid_o(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_inst_valid_o(result);
           svSetScope(prev);
        }
void getBitWidth_io_inst_out(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_inst_out(result);
           svSetScope(prev);
        }
void getBits_io_inst_out(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_inst_out(result);
           svSetScope(prev);
        }
void getBitWidth_io_jump(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_jump(result);
           svSetScope(prev);
        }
void getBits_io_jump(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_jump(result);
           svSetScope(prev);
        }
void setBits_io_jump(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_io_jump(data);
           svSetScope(prev);
        }
void getBitWidth_io_next_pc(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_next_pc(result);
           svSetScope(prev);
        }
void getBits_io_next_pc(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_next_pc(result);
           svSetScope(prev);
        }
void setBits_io_next_pc(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_io_next_pc(data);
           svSetScope(prev);
        }
void getBitWidth_io_stall_out(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_stall_out(result);
           svSetScope(prev);
        }
void getBits_io_stall_out(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_stall_out(result);
           svSetScope(prev);
        }
void getBitWidth_io_stall_in(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_stall_in(result);
           svSetScope(prev);
        }
void getBits_io_stall_in(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_stall_in(result);
           svSetScope(prev);
        }
void setBits_io_stall_in(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_io_stall_in(data);
           svSetScope(prev);
        }
void getBitWidth_io_if_interface_read_addr_bits(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_if_interface_read_addr_bits(result);
           svSetScope(prev);
        }
void getBits_io_if_interface_read_addr_bits(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_if_interface_read_addr_bits(result);
           svSetScope(prev);
        }
void getBitWidth_io_if_interface_read_addr_valid(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_if_interface_read_addr_valid(result);
           svSetScope(prev);
        }
void getBits_io_if_interface_read_addr_valid(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_if_interface_read_addr_valid(result);
           svSetScope(prev);
        }
void getBitWidth_io_if_interface_read_addr_ready(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_if_interface_read_addr_ready(result);
           svSetScope(prev);
        }
void getBits_io_if_interface_read_addr_ready(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_if_interface_read_addr_ready(result);
           svSetScope(prev);
        }
void setBits_io_if_interface_read_addr_ready(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_io_if_interface_read_addr_ready(data);
           svSetScope(prev);
        }
void getBitWidth_io_if_interface_read_data_bits(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_if_interface_read_data_bits(result);
           svSetScope(prev);
        }
void getBits_io_if_interface_read_data_bits(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_if_interface_read_data_bits(result);
           svSetScope(prev);
        }
void setBits_io_if_interface_read_data_bits(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_io_if_interface_read_data_bits(data);
           svSetScope(prev);
        }
void getBitWidth_io_if_interface_read_data_valid(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_if_interface_read_data_valid(result);
           svSetScope(prev);
        }
void getBits_io_if_interface_read_data_valid(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_if_interface_read_data_valid(result);
           svSetScope(prev);
        }
void setBits_io_if_interface_read_data_valid(const svBitVecVal* data) {
           svScope prev = setScopeToTestBench();
           setBitsImpl_io_if_interface_read_data_valid(data);
           svSetScope(prev);
        }
void getBitWidth_io_if_interface_read_data_ready(int* result) {
           svScope prev = setScopeToTestBench();
           getBitWidthImpl_io_if_interface_read_data_ready(result);
           svSetScope(prev);
        }
void getBits_io_if_interface_read_data_ready(svBitVecVal* result) {
           svScope prev = setScopeToTestBench();
           getBitsImpl_io_if_interface_read_data_ready(result);
           svSetScope(prev);
        }

int port_getter(int id, int *bitWidth, void (**getter)(uint8_t*)) {
  switch (id) {
    case 0: // clock
      getBitWidth_clock(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_clock;
      return 0;
    case 1: // reset
      getBitWidth_reset(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_reset;
      return 0;
    case 2: // io_inst_valid_o
      getBitWidth_io_inst_valid_o(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_inst_valid_o;
      return 0;
    case 3: // io_inst_out
      getBitWidth_io_inst_out(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_inst_out;
      return 0;
    case 4: // io_jump
      getBitWidth_io_jump(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_jump;
      return 0;
    case 5: // io_next_pc
      getBitWidth_io_next_pc(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_next_pc;
      return 0;
    case 6: // io_stall_out
      getBitWidth_io_stall_out(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_stall_out;
      return 0;
    case 7: // io_stall_in
      getBitWidth_io_stall_in(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_stall_in;
      return 0;
    case 8: // io_if_interface_read_addr_bits
      getBitWidth_io_if_interface_read_addr_bits(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_if_interface_read_addr_bits;
      return 0;
    case 9: // io_if_interface_read_addr_valid
      getBitWidth_io_if_interface_read_addr_valid(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_if_interface_read_addr_valid;
      return 0;
    case 10: // io_if_interface_read_addr_ready
      getBitWidth_io_if_interface_read_addr_ready(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_if_interface_read_addr_ready;
      return 0;
    case 11: // io_if_interface_read_data_bits
      getBitWidth_io_if_interface_read_data_bits(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_if_interface_read_data_bits;
      return 0;
    case 12: // io_if_interface_read_data_valid
      getBitWidth_io_if_interface_read_data_valid(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_if_interface_read_data_valid;
      return 0;
    case 13: // io_if_interface_read_data_ready
      getBitWidth_io_if_interface_read_data_ready(bitWidth);
      *getter = (void(*)(uint8_t*))getBits_io_if_interface_read_data_ready;
      return 0;
    default:
      return -1;
  }
}

int port_setter(int id, int *bitWidth, void (**setter)(const uint8_t*)) {
  switch (id) {
    case 0: // clock
      getBitWidth_clock(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_clock;
      return 0;
    case 1: // reset
      getBitWidth_reset(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_reset;
      return 0;
    case 4: // io_jump
      getBitWidth_io_jump(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_io_jump;
      return 0;
    case 5: // io_next_pc
      getBitWidth_io_next_pc(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_io_next_pc;
      return 0;
    case 7: // io_stall_in
      getBitWidth_io_stall_in(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_io_stall_in;
      return 0;
    case 10: // io_if_interface_read_addr_ready
      getBitWidth_io_if_interface_read_addr_ready(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_io_if_interface_read_addr_ready;
      return 0;
    case 11: // io_if_interface_read_data_bits
      getBitWidth_io_if_interface_read_data_bits(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_io_if_interface_read_data_bits;
      return 0;
    case 12: // io_if_interface_read_data_valid
      getBitWidth_io_if_interface_read_data_valid(bitWidth);
      *setter = (void(*)(const uint8_t*))setBits_io_if_interface_read_data_valid;
      return 0;
    default:
      return -1;
  }
}

} // extern "C"

