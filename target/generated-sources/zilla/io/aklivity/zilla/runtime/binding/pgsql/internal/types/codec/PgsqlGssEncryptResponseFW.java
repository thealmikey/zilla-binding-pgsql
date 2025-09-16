// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.codec;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlGssEncryptResponseFW extends Flyweight {
  public static final int FIELD_OFFSET_ANSWER = 0;

  private static final int FIELD_SIZE_ANSWER = 1;

  public int answer() {
    return (int)(buffer().getByte(offset() + FIELD_OFFSET_ANSWER) & 0xFF);
  }

  @Override
  public PgsqlGssEncryptResponseFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlGssEncryptResponseFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return offset() + FIELD_OFFSET_ANSWER + FIELD_SIZE_ANSWER;
  }

  @Override
  public String toString() {
    return String.format("PGSQL_GSS_ENCRYPT_RESPONSE [answer=%d]", answer());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlGssEncryptResponseFW> {
    private static final int INDEX_ANSWER = 0;

    public static final int DEFAULT_ANSWER = 78;

    private static final int FIELD_COUNT = 1;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlGssEncryptResponseFW());
    }

    public Builder answer(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"answer\"", value));
      }
      if (value > 0XFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"answer\"", value));
      }
      assert lastFieldSet == INDEX_ANSWER - 1;
      int newLimit = limit() + FIELD_SIZE_ANSWER;
      checkLimit(newLimit, maxLimit());
      buffer().putByte(limit(), (byte)(value & 0xFF));
      lastFieldSet = INDEX_ANSWER;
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
    public Builder set(PgsqlGssEncryptResponseFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlGssEncryptResponseFW build() {
      if (lastFieldSet < INDEX_ANSWER) {
        answer(DEFAULT_ANSWER);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
