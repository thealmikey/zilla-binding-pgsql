// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

public enum PgsqlStatus {
  IDLE(73),

  TRANSACTION(84),

  ERROR(69);

  private final int value;

  PgsqlStatus(int value) {
    this.value = value;
  }

  public int value() {
    return value;
  }

  public static PgsqlStatus valueOf(int value) {
    switch (value) {
      case 73: {
        return IDLE;
      }
      case 84: {
        return TRANSACTION;
      }
      case 69: {
        return ERROR;
      }
    }
    return null;
  }
}
