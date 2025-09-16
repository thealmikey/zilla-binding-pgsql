// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Array32FW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlBeginExFW extends Flyweight {
  public static final int FIELD_OFFSET_COMPOSITE_ID = 0;

  private static final int FIELD_SIZE_COMPOSITE_ID = 8;

  public static final int FIELD_OFFSET_TYPE_ID = FIELD_OFFSET_COMPOSITE_ID + FIELD_SIZE_COMPOSITE_ID;

  private static final int FIELD_SIZE_TYPE_ID = 4;

  public static final int FIELD_OFFSET_PARAMETERS = FIELD_OFFSET_TYPE_ID + FIELD_SIZE_TYPE_ID;

  private final Array32FW<PgsqlParameterFW> parametersRO = new Array32FW<PgsqlParameterFW>(new PgsqlParameterFW());

  public long compositeId() {
    return buffer().getLong(offset() + FIELD_OFFSET_COMPOSITE_ID);
  }

  public int typeId() {
    return buffer().getInt(offset() + FIELD_OFFSET_TYPE_ID);
  }

  public Array32FW<PgsqlParameterFW> parameters() {
    return parametersRO;
  }

  @Override
  public PgsqlBeginExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    parametersRO.wrap(buffer, offset + FIELD_OFFSET_PARAMETERS, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlBeginExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == parametersRO.tryWrap(buffer, offset + FIELD_OFFSET_PARAMETERS, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return parametersRO.limit();
  }

  @Override
  public String toString() {
    return String.format("PGSQL_BEGIN_EX [compositeId=%d, typeId=%d, parameters=%s]", compositeId(), typeId(), parameters());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlBeginExFW> {
    private static final int INDEX_COMPOSITE_ID = 0;

    public static final long DEFAULT_COMPOSITE_ID = 0;

    private static final int INDEX_TYPE_ID = 1;

    private static final int INDEX_PARAMETERS = 2;

    private static final int FIELD_COUNT = 3;

    private final Array32FW.Builder<PgsqlParameterFW.Builder, PgsqlParameterFW> parametersRW = new Array32FW.Builder<PgsqlParameterFW.Builder, PgsqlParameterFW>(new PgsqlParameterFW.Builder(), new PgsqlParameterFW());

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlBeginExFW());
    }

    public Builder compositeId(long value) {
      assert lastFieldSet == INDEX_COMPOSITE_ID - 1;
      int newLimit = limit() + FIELD_SIZE_COMPOSITE_ID;
      checkLimit(newLimit, maxLimit());
      buffer().putLong(limit(), value);
      lastFieldSet = INDEX_COMPOSITE_ID;
      limit(newLimit);
      return this;
    }

    public Builder typeId(int value) {
      if (lastFieldSet < INDEX_COMPOSITE_ID) {
        compositeId(DEFAULT_COMPOSITE_ID);
      }
      assert lastFieldSet == INDEX_TYPE_ID - 1;
      int newLimit = limit() + FIELD_SIZE_TYPE_ID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_TYPE_ID;
      limit(newLimit);
      return this;
    }

    public Builder parameters(
        Consumer<Array32FW.Builder<PgsqlParameterFW.Builder, PgsqlParameterFW>> mutator) {
      assert lastFieldSet == INDEX_PARAMETERS - 1;
      Array32FW.Builder<PgsqlParameterFW.Builder, PgsqlParameterFW> parametersRW = this.parametersRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(parametersRW);
      limit(parametersRW.build().limit());
      lastFieldSet = INDEX_PARAMETERS;
      return this;
    }

    public Builder parameters(Array32FW<PgsqlParameterFW> field) {
      assert lastFieldSet == INDEX_PARAMETERS - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_PARAMETERS;
      return this;
    }

    public Builder parametersItem(Consumer<PgsqlParameterFW.Builder> mutator) {
      assert lastFieldSet >= INDEX_PARAMETERS - 1;
      if (lastFieldSet < INDEX_PARAMETERS) {
        parametersRW.wrap(buffer(), limit(), maxLimit());
      }
      parametersRW.item(mutator);
      limit(parametersRW.build().limit());
      lastFieldSet = INDEX_PARAMETERS;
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
    public Builder set(PgsqlBeginExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlBeginExFW build() {
      if (lastFieldSet < INDEX_PARAMETERS) {
        parameters(b -> { });
      }
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
