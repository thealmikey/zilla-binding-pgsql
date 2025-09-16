// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlDataExFW extends Flyweight {
  private static final int FIELD_SIZE_COMPOSITE_ID = BitUtil.SIZE_OF_LONG;

  public static final int FIELD_OFFSET_COMPOSITE_ID = 0;

  private static final int FIELD_SIZE_TYPE_ID = BitUtil.SIZE_OF_INT;

  public static final int FIELD_OFFSET_TYPE_ID = FIELD_OFFSET_COMPOSITE_ID + FIELD_SIZE_COMPOSITE_ID;

  private static final int FIELD_SIZE_KIND = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_OFFSET_KIND = FIELD_OFFSET_TYPE_ID + FIELD_SIZE_TYPE_ID;

  public static final int KIND_ROW = 68;

  public static final int FIELD_OFFSET_ROW = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_QUERY = 81;

  public static final int FIELD_OFFSET_QUERY = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private PgsqlRowDataExFW rowRO;

  private PgsqlQueryDataExFW queryRO;

  public int kind() {
    return buffer().getByte(offset() + FIELD_OFFSET_KIND) & 0xFF;
  }

  public long compositeId() {
    return buffer().getLong(offset() + FIELD_OFFSET_COMPOSITE_ID);
  }

  public int typeId() {
    return buffer().getInt(offset() + FIELD_OFFSET_TYPE_ID);
  }

  public PgsqlRowDataExFW row() {
    if (rowRO == null) {
      rowRO = new PgsqlRowDataExFW();
    }
    return rowRO;
  }

  public PgsqlQueryDataExFW query() {
    if (queryRO == null) {
      queryRO = new PgsqlQueryDataExFW();
    }
    return queryRO;
  }

  @Override
  public PgsqlDataExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    switch (kind()) {
      case KIND_ROW: {
        if (row().tryWrap(buffer, offset + FIELD_OFFSET_ROW, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_QUERY: {
        if (query().tryWrap(buffer, offset + FIELD_OFFSET_QUERY, maxLimit) == null) {
          return null;
        }
        break;
      }
      default: {
        break;
      }
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public PgsqlDataExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case KIND_ROW: {
        row().wrap(buffer, offset + FIELD_OFFSET_ROW, maxLimit);
        break;
      }
      case KIND_QUERY: {
        query().wrap(buffer, offset + FIELD_OFFSET_QUERY, maxLimit);
        break;
      }
      default: {
        break;
      }
    }
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public int limit() {
    switch (kind()) {
      case KIND_ROW: {
        return row().limit();
      }
      case KIND_QUERY: {
        return query().limit();
      }
      default: {
        return offset() + FIELD_OFFSET_TYPE_ID + FIELD_SIZE_TYPE_ID;
      }
    }
  }

  @Override
  public String toString() {
    switch (kind()) {
      case KIND_ROW: {
        return String.format("PGSQL_DATA_EX [compositeId=%d, typeId=%d, row=%s]", compositeId(), typeId(), row());
      }
      case KIND_QUERY: {
        return String.format("PGSQL_DATA_EX [compositeId=%d, typeId=%d, query=%s]", compositeId(), typeId(), query());
      }
      default: {
        return String.format("PGSQL_DATA_EX [typeId=%d]", typeId());
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<PgsqlDataExFW> {
    private static final int INDEX_COMPOSITE_ID = 0;

    public static final long DEFAULT_COMPOSITE_ID = 0;

    private static final int INDEX_TYPE_ID = 1;

    private PgsqlRowDataExFW.Builder rowRW;

    private PgsqlQueryDataExFW.Builder queryRW;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlDataExFW());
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

    public Builder kind(int value) {
      assert lastFieldSet == INDEX_TYPE_ID : "Field \"typeId\" is not set";
      buffer().putByte(offset() + FIELD_OFFSET_KIND, (byte)(value & 0xFF));
      return this;
    }

    private PgsqlRowDataExFW.Builder row() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (rowRW == null) {
        rowRW = new PgsqlRowDataExFW.Builder();
      }
      return rowRW.wrap(buffer(), offset() + FIELD_OFFSET_ROW, newLimit);
    }

    public Builder row(Consumer<PgsqlRowDataExFW.Builder> mutator) {
      kind(KIND_ROW);
      PgsqlRowDataExFW.Builder row = row();
      mutator.accept(row);
      limit(row.build().limit());
      return this;
    }

    public Builder row(PgsqlRowDataExFW field) {
      kind(KIND_ROW);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private PgsqlQueryDataExFW.Builder query() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (queryRW == null) {
        queryRW = new PgsqlQueryDataExFW.Builder();
      }
      return queryRW.wrap(buffer(), offset() + FIELD_OFFSET_QUERY, newLimit);
    }

    public Builder query(Consumer<PgsqlQueryDataExFW.Builder> mutator) {
      kind(KIND_QUERY);
      PgsqlQueryDataExFW.Builder query = query();
      mutator.accept(query);
      limit(query.build().limit());
      return this;
    }

    public Builder query(PgsqlQueryDataExFW field) {
      kind(KIND_QUERY);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    @Override
    public PgsqlDataExFW build() {
      assert lastFieldSet == INDEX_TYPE_ID : "Field \"typeId\" is not set";
      return super.build();
    }

    public Builder wrap(MutableDirectBuffer buffer, int offset, int maxLimit) {
      super.wrap(buffer, offset, maxLimit);
      lastFieldSet = -1;
      return this;
    }
  }
}
