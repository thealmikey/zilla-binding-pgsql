// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlCancelRequestFlushExFW extends Flyweight {
  public static final int FIELD_OFFSET_PID = 0;

  private static final int FIELD_SIZE_PID = 4;

  public static final int FIELD_OFFSET_KEY = FIELD_OFFSET_PID + FIELD_SIZE_PID;

  private static final int FIELD_SIZE_KEY = 4;

  public int pid() {
    return buffer().getInt(offset() + FIELD_OFFSET_PID);
  }

  public int key() {
    return buffer().getInt(offset() + FIELD_OFFSET_KEY);
  }

  @Override
  public PgsqlCancelRequestFlushExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlCancelRequestFlushExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return String.format("PGSQL_CANCEL_REQUEST_FLUSH_EX [pid=%d, key=%d]", pid(), key());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlCancelRequestFlushExFW> {
    private static final int INDEX_PID = 0;

    public static final int DEFAULT_PID = 0;

    private static final int INDEX_KEY = 1;

    public static final int DEFAULT_KEY = 0;

    private static final int FIELD_COUNT = 2;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlCancelRequestFlushExFW());
    }

    public Builder pid(int value) {
      assert lastFieldSet == INDEX_PID - 1;
      int newLimit = limit() + FIELD_SIZE_PID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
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
      buffer().putInt(limit(), value);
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
    public Builder set(PgsqlCancelRequestFlushExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlCancelRequestFlushExFW build() {
      if (lastFieldSet < INDEX_KEY) {
        key(DEFAULT_KEY);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
