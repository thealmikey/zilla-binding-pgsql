// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

public enum PgsqlMessageType {
  QUERY(81),

  ROW(68),

  TYPE(84),

  COMPLETION(67),

  NOTICE(78),

  ERROR(69),

  CANCEL_REQUEST(255),

  READY(90);

  private final int value;

  PgsqlMessageType(int value) {
    this.value = value;
  }

  public int value() {
    return value;
  }

  public static PgsqlMessageType valueOf(int value) {
    switch (value) {
      case 81: {
        return QUERY;
      }
      case 68: {
        return ROW;
      }
      case 84: {
        return TYPE;
      }
      case 67: {
        return COMPLETION;
      }
      case 78: {
        return NOTICE;
      }
      case 69: {
        return ERROR;
      }
      case 255: {
        return CANCEL_REQUEST;
      }
      case 90: {
        return READY;
      }
    }
    return null;
  }
}
