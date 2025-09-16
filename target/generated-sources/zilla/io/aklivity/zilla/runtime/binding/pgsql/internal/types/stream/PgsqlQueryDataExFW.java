// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlQueryDataExFW extends Flyweight {
  public static final int FIELD_OFFSET_DEFERRED = 0;

  private static final int FIELD_SIZE_DEFERRED = 4;

  public int deferred() {
    return buffer().getInt(offset() + FIELD_OFFSET_DEFERRED);
  }

  @Override
  public PgsqlQueryDataExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlQueryDataExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return offset() + FIELD_OFFSET_DEFERRED + FIELD_SIZE_DEFERRED;
  }

  @Override
  public String toString() {
    return String.format("PGSQL_QUERY_DATA_EX [deferred=%d]", deferred());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlQueryDataExFW> {
    private static final int INDEX_DEFERRED = 0;

    public static final int DEFAULT_DEFERRED = 0;

    private static final int FIELD_COUNT = 1;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlQueryDataExFW());
    }

    public Builder deferred(int value) {
      assert lastFieldSet == INDEX_DEFERRED - 1;
      int newLimit = limit() + FIELD_SIZE_DEFERRED;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_DEFERRED;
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
    public Builder set(PgsqlQueryDataExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlQueryDataExFW build() {
      if (lastFieldSet < INDEX_DEFERRED) {
        deferred(DEFAULT_DEFERRED);
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
