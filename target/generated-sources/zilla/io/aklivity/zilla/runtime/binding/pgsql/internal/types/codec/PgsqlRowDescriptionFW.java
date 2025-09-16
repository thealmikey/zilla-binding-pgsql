// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.codec;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.nio.ByteOrder;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlRowDescriptionFW extends Flyweight {
  public static final int FIELD_OFFSET_TABLE_OID = 0;

  private static final int FIELD_SIZE_TABLE_OID = 4;

  public static final int FIELD_OFFSET_INDEX = FIELD_OFFSET_TABLE_OID + FIELD_SIZE_TABLE_OID;

  private static final int FIELD_SIZE_INDEX = 2;

  public static final int FIELD_OFFSET_TYPE_OID = FIELD_OFFSET_INDEX + FIELD_SIZE_INDEX;

  private static final int FIELD_SIZE_TYPE_OID = 4;

  public static final int FIELD_OFFSET_LENGTH = FIELD_OFFSET_TYPE_OID + FIELD_SIZE_TYPE_OID;

  private static final int FIELD_SIZE_LENGTH = 2;

  public static final int FIELD_OFFSET_MODIFIER = FIELD_OFFSET_LENGTH + FIELD_SIZE_LENGTH;

  private static final int FIELD_SIZE_MODIFIER = 4;

  public static final int FIELD_OFFSET_FORMAT = FIELD_OFFSET_MODIFIER + FIELD_SIZE_MODIFIER;

  private static final int FIELD_SIZE_FORMAT = 2;

  public int tableOid() {
    return buffer().getInt(offset() + FIELD_OFFSET_TABLE_OID, ByteOrder.BIG_ENDIAN);
  }

  public short index() {
    return buffer().getShort(offset() + FIELD_OFFSET_INDEX, ByteOrder.BIG_ENDIAN);
  }

  public int typeOid() {
    return buffer().getInt(offset() + FIELD_OFFSET_TYPE_OID, ByteOrder.BIG_ENDIAN);
  }

  public short length() {
    return buffer().getShort(offset() + FIELD_OFFSET_LENGTH, ByteOrder.BIG_ENDIAN);
  }

  public int modifier() {
    return buffer().getInt(offset() + FIELD_OFFSET_MODIFIER, ByteOrder.BIG_ENDIAN);
  }

  public short format() {
    return buffer().getShort(offset() + FIELD_OFFSET_FORMAT, ByteOrder.BIG_ENDIAN);
  }

  @Override
  public PgsqlRowDescriptionFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlRowDescriptionFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return offset() + FIELD_OFFSET_FORMAT + FIELD_SIZE_FORMAT;
  }

  @Override
  public String toString() {
    return String.format("PGSQL_ROW_DESCRIPTION [tableOid=%d, index=%d, typeOid=%d, length=%d, modifier=%d, format=%d]", tableOid(), index(), typeOid(), length(), modifier(), format());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlRowDescriptionFW> {
    private static final int INDEX_TABLE_OID = 0;

    private static final int INDEX_INDEX = 1;

    private static final int INDEX_TYPE_OID = 2;

    private static final int INDEX_LENGTH = 3;

    private static final int INDEX_MODIFIER = 4;

    private static final int INDEX_FORMAT = 5;

    private static final int FIELD_COUNT = 6;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlRowDescriptionFW());
    }

    public Builder tableOid(int value) {
      assert lastFieldSet == INDEX_TABLE_OID - 1;
      int newLimit = limit() + FIELD_SIZE_TABLE_OID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_TABLE_OID;
      limit(newLimit);
      return this;
    }

    public Builder index(short value) {
      assert lastFieldSet == INDEX_INDEX - 1;
      int newLimit = limit() + FIELD_SIZE_INDEX;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_INDEX;
      limit(newLimit);
      return this;
    }

    public Builder typeOid(int value) {
      assert lastFieldSet == INDEX_TYPE_OID - 1;
      int newLimit = limit() + FIELD_SIZE_TYPE_OID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_TYPE_OID;
      limit(newLimit);
      return this;
    }

    public Builder length(short value) {
      assert lastFieldSet == INDEX_LENGTH - 1;
      int newLimit = limit() + FIELD_SIZE_LENGTH;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_LENGTH;
      limit(newLimit);
      return this;
    }

    public Builder modifier(int value) {
      assert lastFieldSet == INDEX_MODIFIER - 1;
      int newLimit = limit() + FIELD_SIZE_MODIFIER;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_MODIFIER;
      limit(newLimit);
      return this;
    }

    public Builder format(short value) {
      assert lastFieldSet == INDEX_FORMAT - 1;
      int newLimit = limit() + FIELD_SIZE_FORMAT;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value, ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_FORMAT;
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
    public Builder set(PgsqlRowDescriptionFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlRowDescriptionFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
