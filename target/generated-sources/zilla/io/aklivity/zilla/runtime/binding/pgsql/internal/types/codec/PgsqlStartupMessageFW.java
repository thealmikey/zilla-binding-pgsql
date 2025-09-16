// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.codec;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.nio.ByteOrder;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlStartupMessageFW extends Flyweight {
  public static final int FIELD_OFFSET_LENGTH = 0;

  private static final int FIELD_SIZE_LENGTH = 4;

  public static final int FIELD_OFFSET_MAJOR_VERSION = FIELD_OFFSET_LENGTH + FIELD_SIZE_LENGTH;

  private static final int FIELD_SIZE_MAJOR_VERSION = 2;

  public static final int FIELD_OFFSET_MINOR_VERSION = FIELD_OFFSET_MAJOR_VERSION + FIELD_SIZE_MAJOR_VERSION;

  private static final int FIELD_SIZE_MINOR_VERSION = 2;

  public int length() {
    return buffer().getInt(offset() + FIELD_OFFSET_LENGTH, ByteOrder.BIG_ENDIAN);
  }

  public int majorVersion() {
    return (int)(buffer().getShort(offset() + FIELD_OFFSET_MAJOR_VERSION, ByteOrder.BIG_ENDIAN) & 0xFFFF);
  }

  public int minorVersion() {
    return (int)(buffer().getShort(offset() + FIELD_OFFSET_MINOR_VERSION, ByteOrder.BIG_ENDIAN) & 0xFFFF);
  }

  @Override
  public PgsqlStartupMessageFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlStartupMessageFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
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
    return offset() + FIELD_OFFSET_MINOR_VERSION + FIELD_SIZE_MINOR_VERSION;
  }

  @Override
  public String toString() {
    return String.format("PGSQL_STARTUP_MESSAGE [length=%d, majorVersion=%d, minorVersion=%d]", length(), majorVersion(), minorVersion());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlStartupMessageFW> {
    private static final int INDEX_LENGTH = 0;

    private static final int INDEX_MAJOR_VERSION = 1;

    private static final int INDEX_MINOR_VERSION = 2;

    private static final int FIELD_COUNT = 3;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlStartupMessageFW());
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

    public Builder majorVersion(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"majorVersion\"", value));
      }
      if (value > 0xFFFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"majorVersion\"", value));
      }
      assert lastFieldSet == INDEX_MAJOR_VERSION - 1;
      int newLimit = limit() + FIELD_SIZE_MAJOR_VERSION;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), (short)(value & 0xFFFF), ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_MAJOR_VERSION;
      limit(newLimit);
      return this;
    }

    public Builder minorVersion(int value) {
      if (value < 0) {
        throw new IllegalArgumentException(String.format("Value %d too low for field \"minorVersion\"", value));
      }
      if (value > 0xFFFF) {
        throw new IllegalArgumentException(String.format("Value %d too high for field \"minorVersion\"", value));
      }
      assert lastFieldSet == INDEX_MINOR_VERSION - 1;
      int newLimit = limit() + FIELD_SIZE_MINOR_VERSION;
      checkLimit(newLimit, maxLimit());
      buffer().putShort(limit(), (short)(value & 0xFFFF), ByteOrder.BIG_ENDIAN);
      lastFieldSet = INDEX_MINOR_VERSION;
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
    public Builder set(PgsqlStartupMessageFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlStartupMessageFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
