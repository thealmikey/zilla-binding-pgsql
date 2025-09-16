// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

public enum PgsqlFormat {
  TEXT(0),

  BINARY(1);

  private final int value;

  PgsqlFormat(int value) {
    this.value = value;
  }

  public int value() {
    return value;
  }

  public static PgsqlFormat valueOf(int value) {
    switch (value) {
      case 0: {
        return TEXT;
      }
      case 1: {
        return BINARY;
      }
    }
    return null;
  }
}
