// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Array32FW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlTypeFlushExFW extends Flyweight {
  public static final int FIELD_OFFSET_COLUMNS = 0;

  private final Array32FW<PgsqlColumnInfoFW> columnsRO = new Array32FW<PgsqlColumnInfoFW>(new PgsqlColumnInfoFW());

  public Array32FW<PgsqlColumnInfoFW> columns() {
    return columnsRO;
  }

  @Override
  public PgsqlTypeFlushExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    columnsRO.wrap(buffer, offset + FIELD_OFFSET_COLUMNS, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlTypeFlushExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == columnsRO.tryWrap(buffer, offset + FIELD_OFFSET_COLUMNS, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return columnsRO.limit();
  }

  @Override
  public String toString() {
    return String.format("PGSQL_TYPE_FLUSH_EX [columns=%s]", columns());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlTypeFlushExFW> {
    private static final int INDEX_COLUMNS = 0;

    private static final int FIELD_COUNT = 1;

    private final Array32FW.Builder<PgsqlColumnInfoFW.Builder, PgsqlColumnInfoFW> columnsRW = new Array32FW.Builder<PgsqlColumnInfoFW.Builder, PgsqlColumnInfoFW>(new PgsqlColumnInfoFW.Builder(), new PgsqlColumnInfoFW());

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlTypeFlushExFW());
    }

    public Builder columns(
        Consumer<Array32FW.Builder<PgsqlColumnInfoFW.Builder, PgsqlColumnInfoFW>> mutator) {
      assert lastFieldSet == INDEX_COLUMNS - 1;
      Array32FW.Builder<PgsqlColumnInfoFW.Builder, PgsqlColumnInfoFW> columnsRW = this.columnsRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(columnsRW);
      limit(columnsRW.build().limit());
      lastFieldSet = INDEX_COLUMNS;
      return this;
    }

    public Builder columns(Array32FW<PgsqlColumnInfoFW> field) {
      assert lastFieldSet == INDEX_COLUMNS - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_COLUMNS;
      return this;
    }

    public Builder columnsItem(Consumer<PgsqlColumnInfoFW.Builder> mutator) {
      assert lastFieldSet >= INDEX_COLUMNS - 1;
      if (lastFieldSet < INDEX_COLUMNS) {
        columnsRW.wrap(buffer(), limit(), maxLimit());
      }
      columnsRW.item(mutator);
      limit(columnsRW.build().limit());
      lastFieldSet = INDEX_COLUMNS;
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
    public Builder set(PgsqlTypeFlushExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlTypeFlushExFW build() {
      if (lastFieldSet < INDEX_COLUMNS) {
        columns(b -> { });
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
