// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.codec;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.nio.ByteOrder;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlCancelRequestMessageFW extends Flyweight {
  public static final int FIELD_OFFSET_LENGTH = 0;

  private static final int FIELD_SIZE_LENGTH = 4;

  public static final int FIELD_OFFSET_CODE = FIELD_OFFSET_LENGTH + FIELD_SIZE_LENGTH;

  private static final int FIELD_SIZE_CODE = 4;

  public static final int FIELD_OFFSET_PID = FIELD_OFFSET_CODE + FIELD_SIZE_CODE;

  private static final int FIELD_SIZE_PID = 4;

  public static final int FIELD_OFFSET_KEY = FIELD_OFFSET_PID + FIELD_SIZE_PID;

  private static final int FIELD_SIZE_KEY = 4;

  public int length() {
    return buffer().getInt(offset() + FIELD_OFFSET_LENGTH, ByteOrder.BIG_ENDIAN);
  }

  public int code() {
    return buffer().getInt(offset() + FIELD_OFFSET_CODE, ByteOrder.BIG_ENDIAN);
  }

  public int pid() {
    return buffer().getInt(offset() + FIELD_OFFSET_PID, ByteOrder.BIG_ENDIAN);
  }

  public int key() {
    return buffer().getInt(offset() + FIELD_OFFSET_KEY, ByteOrder.BIG_ENDIAN);
  }

  @Override
  public PgsqlCancelRequestMessageFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlCancelRequestMessageFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return String.format("PGSQL_CANCEL_REQUEST_MESSAGE [length=%d, code=%d, pid=%d, key=%d]", length(), code(), pid(), key());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlCancelRequestMessageFW> {
    private static final int INDEX_LENGTH = 0;

    private static final int INDEX_CODE = 1;

    public static final int DEFAULT_CODE = 80877102;

    private static final int INDEX_PID = 2;

    public static final int DEFAULT_PID = 0;

    private static final int INDEX_KEY = 3;

    public static final int DEFAULT_KEY = 0;

    private static final int FIELD_COUNT = 4;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlCancelRequestMessageFW());
    }

    public Builder length(int value) {
      assert lastFieldSet == INDEX_LENGTH - 1;
      int newLimit = limit() + FIELD_SIZE_LENGTH;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_LENGTH;
      limit(newLimit);
      return this;
    }

    public Builder code(int value) {
      assert lastFieldSet == INDEX_CODE - 1;
      int newLimit = limit() + FIELD_SIZE_CODE;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_CODE;
      limit(newLimit);
      return this;
    }

    public Builder pid(int value) {
      if (lastFieldSet < INDEX_CODE) {
        code(DEFAULT_CODE);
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
    public Builder set(PgsqlCancelRequestMessageFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlCancelRequestMessageFW build() {
      if (lastFieldSet < INDEX_KEY) {
        key(DEFAULT_KEY);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
