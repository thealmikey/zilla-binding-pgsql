// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.codec;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.nio.ByteOrder;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlBackendKeyMessageFW extends Flyweight {
  public static final int FIELD_OFFSET_TYPE = 0;

  private static final int FIELD_SIZE_TYPE = 1;

  public static final int FIELD_OFFSET_LENGTH = FIELD_OFFSET_TYPE + FIELD_SIZE_TYPE;

  private static final int FIELD_SIZE_LENGTH = 4;

  public static final int FIELD_OFFSET_PID = FIELD_OFFSET_LENGTH + FIELD_SIZE_LENGTH;

  private static final int FIELD_SIZE_PID = 4;

  public static final int FIELD_OFFSET_KEY = FIELD_OFFSET_PID + FIELD_SIZE_PID;

  private static final int FIELD_SIZE_KEY = 4;

  public int type() {
    return (int)(buffer().getByte(offset() + FIELD_OFFSET_TYPE) & 0xFF);
  }

  public int length() {
    return buffer().getInt(offset() + FIELD_OFFSET_LENGTH, ByteOrder.BIG_ENDIAN);
  }

  public int pid() {
    return buffer().getInt(offset() + FIELD_OFFSET_PID, ByteOrder.BIG_ENDIAN);
  }

  public int key() {
    return buffer().getInt(offset() + FIELD_OFFSET_KEY, ByteOrder.BIG_ENDIAN);
  }

  @Override
  public PgsqlBackendKeyMessageFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlBackendKeyMessageFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return offset() + FIELD_OFFSET_KEY + FIELD_SIZE_KEY;
  }

  @Override
  public String toString() {
    return String.format("PGSQL_BACKEND_KEY_MESSAGE [type=%d, length=%d, pid=%d, key=%d]", type(), length(), pid(), key());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlBackendKeyMessageFW> {
    private static final int INDEX_TYPE = 0;

    public static final int DEFAULT_TYPE = 75;

    private static final int INDEX_LENGTH = 1;

    public static final int DEFAULT_LENGTH = 12;

    private static final int INDEX_PID = 2;

    public static final int DEFAULT_PID = 0;

    private static final int INDEX_KEY = 3;

    public static final int DEFAULT_KEY = 0;

    private static final int FIELD_COUNT = 4;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlBackendKeyMessageFW());
    }

    public Builder type(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"type\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"type\"", value));
      }
      assert lastFieldSet == INDEX_TYPE - 1;
      int newLimit = limit() + FIELD_SIZE_TYPE;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      lastFieldSet = INDEX_TYPE;
      limit(newLimit);
      return this;
    }

    public Builder length(int value) {
      if (lastFieldSet < INDEX_TYPE) {
        type(DEFAULT_TYPE);
      }
      assert lastFieldSet == INDEX_LENGTH - 1;
      int newLimit = limit() + FIELD_SIZE_LENGTH;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_LENGTH;
      limit(newLimit);
      return this;
    }

    public Builder pid(int value) {
      if (lastFieldSet < INDEX_LENGTH) {
        length(DEFAULT_LENGTH);
      }
      assert lastFieldSet == INDEX_PID - 1;
      int newLimit = limit() + FIELD_SIZE_PID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_PID;
      limit(newLimit);
      return this;
    }

    public Builder key(int value) {
      if (lastFieldSet < INDEX_PID) {
        pid(DEFAULT_PID);
      }
      assert lastFieldSet == INDEX_KEY - 1;
      int newLimit = limit() + FIELD_SIZE_KEY;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_KEY;
      limit(newLimit);
      return this;
    }

    @Override
    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      limit(offset);
      return this;
    }

    @Override
    public Builder wrap(ArrayFW.Builder<?, ?, ?> array) {
      super.wrap(array);
      lastFieldSet = -1;
      return this;
    }

    @Override
    public Builder rewrap() {
      super.rewrap();
      return this;
    }

    @Override
    public Builder set(PgsqlBackendKeyMessageFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlBackendKeyMessageFW build() {
      if (lastFieldSet < INDEX_KEY) {
        key(DEFAULT_KEY);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
