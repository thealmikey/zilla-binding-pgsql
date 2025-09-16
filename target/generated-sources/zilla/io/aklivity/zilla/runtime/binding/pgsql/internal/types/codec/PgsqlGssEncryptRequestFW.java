// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.codec;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.nio.ByteOrder;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlGssEncryptRequestFW extends Flyweight {
  public static final int FIELD_OFFSET_LENGTH = 0;

  private static final int FIELD_SIZE_LENGTH = 4;

  public static final int FIELD_OFFSET_CODE = FIELD_OFFSET_LENGTH + FIELD_SIZE_LENGTH;

  private static final int FIELD_SIZE_CODE = 4;

  public int length() {
    return buffer().getInt(offset() + FIELD_OFFSET_LENGTH, ByteOrder.BIG_ENDIAN);
  }

  public int code() {
    return buffer().getInt(offset() + FIELD_OFFSET_CODE, ByteOrder.BIG_ENDIAN);
  }

  @Override
  public PgsqlGssEncryptRequestFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlGssEncryptRequestFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return offset() + FIELD_OFFSET_CODE + FIELD_SIZE_CODE;
  }

  @Override
  public String toString() {
    return String.format("PGSQL_GSS_ENCRYPT_REQUEST [length=%d, code=%d]", length(), code());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlGssEncryptRequestFW> {
    private static final int INDEX_LENGTH = 0;

    public static final int DEFAULT_LENGTH = 4;

    private static final int INDEX_CODE = 1;

    public static final int DEFAULT_CODE = 80877104;

    private static final int FIELD_COUNT = 2;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlGssEncryptRequestFW());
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
      if (lastFieldSet < INDEX_LENGTH) {
        length(DEFAULT_LENGTH);
      }
      assert lastFieldSet == INDEX_CODE - 1;
      int newLimit = limit() + FIELD_SIZE_CODE;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_CODE;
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
    public Builder set(PgsqlGssEncryptRequestFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlGssEncryptRequestFW build() {
      if (lastFieldSet < INDEX_CODE) {
        code(DEFAULT_CODE);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
