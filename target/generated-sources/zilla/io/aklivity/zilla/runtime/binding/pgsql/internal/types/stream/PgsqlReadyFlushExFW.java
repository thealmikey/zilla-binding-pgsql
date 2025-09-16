// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlReadyFlushExFW extends Flyweight {
  public static final int FIELD_OFFSET_STATUS = 0;

  private final PgsqlStatusFW statusRO = new PgsqlStatusFW();

  public PgsqlStatusFW status() {
    return statusRO;
  }

  @Override
  public PgsqlReadyFlushExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    statusRO.wrap(buffer, offset + FIELD_OFFSET_STATUS, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlReadyFlushExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == statusRO.tryWrap(buffer, offset + FIELD_OFFSET_STATUS, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return statusRO.limit();
  }

  @Override
  public String toString() {
    return String.format("PGSQL_READY_FLUSH_EX [status=%s]", status());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlReadyFlushExFW> {
    private static final int INDEX_STATUS = 0;

    private static final int FIELD_COUNT = 1;

    private final PgsqlStatusFW.Builder statusRW = new PgsqlStatusFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlReadyFlushExFW());
    }

    public Builder status(Consumer<PgsqlStatusFW.Builder> mutator) {
      assert lastFieldSet == INDEX_STATUS - 1;
      PgsqlStatusFW.Builder statusRW = this.statusRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(statusRW);
      limit(statusRW.build().limit());
      lastFieldSet = INDEX_STATUS;
      return this;
    }

    public Builder status(PgsqlStatusFW field) {
      assert lastFieldSet == INDEX_STATUS - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_STATUS;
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
    public Builder set(PgsqlReadyFlushExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlReadyFlushExFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
