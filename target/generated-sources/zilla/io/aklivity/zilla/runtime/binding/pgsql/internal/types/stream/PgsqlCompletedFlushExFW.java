// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.String16FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlCompletedFlushExFW extends Flyweight {
  public static final int FIELD_OFFSET_TAG = 0;

  private final String16FW tagRO = new String16FW();

  public String16FW tag() {
    return tagRO;
  }

  @Override
  public PgsqlCompletedFlushExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    tagRO.wrap(buffer, offset + FIELD_OFFSET_TAG, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlCompletedFlushExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == tagRO.tryWrap(buffer, offset + FIELD_OFFSET_TAG, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return tagRO.limit();
  }

  @Override
  public String toString() {
    return String.format("PGSQL_COMPLETED_FLUSH_EX [tag=%s]", tagRO.asString());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlCompletedFlushExFW> {
    private static final int INDEX_TAG = 0;

    private static final int FIELD_COUNT = 1;

    private final String16FW.Builder tagRW = new String16FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlCompletedFlushExFW());
    }

    private String16FW.Builder tag() {
      assert lastFieldSet == INDEX_TAG - 1;
      return tagRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder tag(String value) {
      String16FW.Builder tagRW = tag();
      tagRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_TAG;
      limit(tagRW.build().limit());
      return this;
    }

    public Builder tag(String16FW value) {
      String16FW.Builder tagRW = tag();
      tagRW.set(value);
      lastFieldSet = INDEX_TAG;
      limit(tagRW.build().limit());
      return this;
    }

    public Builder tag(DirectBuffer buffer, int offset, int length) {
      String16FW.Builder tagRW = tag();
      tagRW.set(buffer, offset, length);
      lastFieldSet = INDEX_TAG;
      limit(tagRW.build().limit());
      return this;
    }

    public Builder tag(Consumer<String16FW.Builder> mutator) {
      String16FW.Builder tagRW = tag();
      mutator.accept(tagRW);
      limit(tagRW.build().limit());
      lastFieldSet = INDEX_TAG;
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
    public Builder set(PgsqlCompletedFlushExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlCompletedFlushExFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
