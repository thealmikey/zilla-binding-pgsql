// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.String16FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlColumnInfoFW extends Flyweight {
  public static final int FIELD_OFFSET_NAME = 0;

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

  private final String16FW nameRO = new String16FW();

  private final PgsqlFormatFW formatRO = new PgsqlFormatFW();

  public String16FW name() {
    return nameRO;
  }

  public int tableOid() {
    return buffer().getInt(nameRO.limit() + FIELD_OFFSET_TABLE_OID);
  }

  public short index() {
    return buffer().getShort(nameRO.limit() + FIELD_OFFSET_INDEX);
  }

  public int typeOid() {
    return buffer().getInt(nameRO.limit() + FIELD_OFFSET_TYPE_OID);
  }

  public short length() {
    return buffer().getShort(nameRO.limit() + FIELD_OFFSET_LENGTH);
  }

  public int modifier() {
    return buffer().getInt(nameRO.limit() + FIELD_OFFSET_MODIFIER);
  }

  public PgsqlFormatFW format() {
    return formatRO;
  }

  @Override
  public PgsqlColumnInfoFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    nameRO.wrap(buffer, offset + FIELD_OFFSET_NAME, maxLimit);
    formatRO.wrap(buffer, nameRO.limit() + FIELD_OFFSET_FORMAT, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlColumnInfoFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == nameRO.tryWrap(buffer, offset + FIELD_OFFSET_NAME, maxLimit)) {
      return null;
    }
    if (null == formatRO.tryWrap(buffer, nameRO.limit() + FIELD_OFFSET_FORMAT, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return formatRO.limit();
  }

  @Override
  public String toString() {
    return String.format("PGSQL_COLUMN_INFO [name=%s, tableOid=%d, index=%d, typeOid=%d, length=%d, modifier=%d, format=%s]", nameRO.asString(), tableOid(), index(), typeOid(), length(), modifier(), format());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlColumnInfoFW> {
    private static final int INDEX_NAME = 0;

    private static final int INDEX_TABLE_OID = 1;

    private static final int INDEX_INDEX = 2;

    private static final int INDEX_TYPE_OID = 3;

    private static final int INDEX_LENGTH = 4;

    private static final int INDEX_MODIFIER = 5;

    private static final int INDEX_FORMAT = 6;

    private static final int FIELD_COUNT = 7;

    private final String16FW.Builder nameRW = new String16FW.Builder();

    private final PgsqlFormatFW.Builder formatRW = new PgsqlFormatFW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlColumnInfoFW());
    }

    private String16FW.Builder name() {
      assert lastFieldSet == INDEX_NAME - 1;
      return nameRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder name(String value) {
      String16FW.Builder nameRW = name();
      nameRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_NAME;
      limit(nameRW.build().limit());
      return this;
    }

    public Builder name(String16FW value) {
      String16FW.Builder nameRW = name();
      nameRW.set(value);
      lastFieldSet = INDEX_NAME;
      limit(nameRW.build().limit());
      return this;
    }

    public Builder name(DirectBuffer buffer, int offset, int length) {
      String16FW.Builder nameRW = name();
      nameRW.set(buffer, offset, length);
      lastFieldSet = INDEX_NAME;
      limit(nameRW.build().limit());
      return this;
    }

    public Builder name(Consumer<String16FW.Builder> mutator) {
      String16FW.Builder nameRW = name();
      mutator.accept(nameRW);
      limit(nameRW.build().limit());
      lastFieldSet = INDEX_NAME;
      return this;
    }

    public Builder tableOid(int value) {
      assert lastFieldSet == INDEX_TABLE_OID - 1;
      int newLimit = limit() + FIELD_SIZE_TABLE_OID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_TABLE_OID;
      limit(newLimit);
      return this;
    }

    public Builder index(short value) {
      assert lastFieldSet == INDEX_INDEX - 1;
      int newLimit = limit() + FIELD_SIZE_INDEX;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value);
      lastFieldSet = INDEX_INDEX;
      limit(newLimit);
      return this;
    }

    public Builder typeOid(int value) {
      assert lastFieldSet == INDEX_TYPE_OID - 1;
      int newLimit = limit() + FIELD_SIZE_TYPE_OID;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_TYPE_OID;
      limit(newLimit);
      return this;
    }

    public Builder length(short value) {
      assert lastFieldSet == INDEX_LENGTH - 1;
      int newLimit = limit() + FIELD_SIZE_LENGTH;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), value);
      lastFieldSet = INDEX_LENGTH;
      limit(newLimit);
      return this;
    }

    public Builder modifier(int value) {
      assert lastFieldSet == INDEX_MODIFIER - 1;
      int newLimit = limit() + FIELD_SIZE_MODIFIER;
      checkLimit(newLimit, maxLimit());
      buffer().putInt(limit(), value);
      lastFieldSet = INDEX_MODIFIER;
      limit(newLimit);
      return this;
    }

    public Builder format(Consumer<PgsqlFormatFW.Builder> mutator) {
      assert lastFieldSet == INDEX_FORMAT - 1;
      PgsqlFormatFW.Builder formatRW = this.formatRW.wrap(buffer(), limit(), maxLimit());
      mutator.accept(formatRW);
      limit(formatRW.build().limit());
      lastFieldSet = INDEX_FORMAT;
      return this;
    }

    public Builder format(PgsqlFormatFW field) {
      assert lastFieldSet == INDEX_FORMAT - 1;
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      lastFieldSet = INDEX_FORMAT;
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
    public Builder set(PgsqlColumnInfoFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlColumnInfoFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
