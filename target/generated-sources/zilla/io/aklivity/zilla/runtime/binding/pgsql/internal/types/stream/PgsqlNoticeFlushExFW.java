// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.ArrayFW;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import io.aklivity.zilla.runtime.binding.pgsql.internal.types.String16FW;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlNoticeFlushExFW extends Flyweight {
  public static final int FIELD_OFFSET_SEVERITY = 0;

  public static final int FIELD_OFFSET_CODE = 0;

  public static final int FIELD_OFFSET_MESSAGE = 0;

  private final String16FW severityRO = new String16FW();

  private final String16FW codeRO = new String16FW();

  private final String16FW messageRO = new String16FW();

  public String16FW severity() {
    return severityRO;
  }

  public String16FW code() {
    return codeRO;
  }

  public String16FW message() {
    return messageRO;
  }

  @Override
  public PgsqlNoticeFlushExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    severityRO.wrap(buffer, offset + FIELD_OFFSET_SEVERITY, maxLimit);
    codeRO.wrap(buffer, severityRO.limit() + FIELD_OFFSET_CODE, maxLimit);
    messageRO.wrap(buffer, codeRO.limit() + FIELD_OFFSET_MESSAGE, maxLimit);
    checkLimit(limit(), maxLimit);
    return this;
  }

  @Override
  public PgsqlNoticeFlushExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (null == super.tryWrap(buffer, offset, maxLimit)) {
      return null;
    }
    if (null == severityRO.tryWrap(buffer, offset + FIELD_OFFSET_SEVERITY, maxLimit)) {
      return null;
    }
    if (null == codeRO.tryWrap(buffer, severityRO.limit() + FIELD_OFFSET_CODE, maxLimit)) {
      return null;
    }
    if (null == messageRO.tryWrap(buffer, codeRO.limit() + FIELD_OFFSET_MESSAGE, maxLimit)) {
      return null;
    }
    if (limit() > maxLimit) {
      return null;
    }
    return this;
  }

  @Override
  public int limit() {
    return messageRO.limit();
  }

  @Override
  public String toString() {
    return String.format("PGSQL_NOTICE_FLUSH_EX [severity=%s, code=%s, message=%s]", severityRO.asString(), codeRO.asString(), messageRO.asString());
  }

  public static final class Builder extends Flyweight.Builder<PgsqlNoticeFlushExFW> {
    private static final int INDEX_SEVERITY = 0;

    private static final int INDEX_CODE = 1;

    private static final int INDEX_MESSAGE = 2;

    private static final int FIELD_COUNT = 3;

    private final String16FW.Builder severityRW = new String16FW.Builder();

    private final String16FW.Builder codeRW = new String16FW.Builder();

    private final String16FW.Builder messageRW = new String16FW.Builder();

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlNoticeFlushExFW());
    }

    private String16FW.Builder severity() {
      assert lastFieldSet == INDEX_SEVERITY - 1;
      return severityRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder severity(String value) {
      String16FW.Builder severityRW = severity();
      severityRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_SEVERITY;
      limit(severityRW.build().limit());
      return this;
    }

    public Builder severity(String16FW value) {
      String16FW.Builder severityRW = severity();
      severityRW.set(value);
      lastFieldSet = INDEX_SEVERITY;
      limit(severityRW.build().limit());
      return this;
    }

    public Builder severity(DirectBuffer buffer, int offset, int length) {
      String16FW.Builder severityRW = severity();
      severityRW.set(buffer, offset, length);
      lastFieldSet = INDEX_SEVERITY;
      limit(severityRW.build().limit());
      return this;
    }

    public Builder severity(Consumer<String16FW.Builder> mutator) {
      String16FW.Builder severityRW = severity();
      mutator.accept(severityRW);
      limit(severityRW.build().limit());
      lastFieldSet = INDEX_SEVERITY;
      return this;
    }

    private String16FW.Builder code() {
      assert lastFieldSet == INDEX_CODE - 1;
      return codeRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder code(String value) {
      String16FW.Builder codeRW = code();
      codeRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_CODE;
      limit(codeRW.build().limit());
      return this;
    }

    public Builder code(String16FW value) {
      String16FW.Builder codeRW = code();
      codeRW.set(value);
      lastFieldSet = INDEX_CODE;
      limit(codeRW.build().limit());
      return this;
    }

    public Builder code(DirectBuffer buffer, int offset, int length) {
      String16FW.Builder codeRW = code();
      codeRW.set(buffer, offset, length);
      lastFieldSet = INDEX_CODE;
      limit(codeRW.build().limit());
      return this;
    }

    public Builder code(Consumer<String16FW.Builder> mutator) {
      String16FW.Builder codeRW = code();
      mutator.accept(codeRW);
      limit(codeRW.build().limit());
      lastFieldSet = INDEX_CODE;
      return this;
    }

    private String16FW.Builder message() {
      assert lastFieldSet == INDEX_MESSAGE - 1;
      return messageRW.wrap(buffer(), limit(), maxLimit());
    }

    public Builder message(String value) {
      String16FW.Builder messageRW = message();
      messageRW.set(value, StandardCharsets.UTF_8);
      lastFieldSet = INDEX_MESSAGE;
      limit(messageRW.build().limit());
      return this;
    }

    public Builder message(String16FW value) {
      String16FW.Builder messageRW = message();
      messageRW.set(value);
      lastFieldSet = INDEX_MESSAGE;
      limit(messageRW.build().limit());
      return this;
    }

    public Builder message(DirectBuffer buffer, int offset, int length) {
      String16FW.Builder messageRW = message();
      messageRW.set(buffer, offset, length);
      lastFieldSet = INDEX_MESSAGE;
      limit(messageRW.build().limit());
      return this;
    }

    public Builder message(Consumer<String16FW.Builder> mutator) {
      String16FW.Builder messageRW = message();
      mutator.accept(messageRW);
      limit(messageRW.build().limit());
      lastFieldSet = INDEX_MESSAGE;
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
    public Builder set(PgsqlNoticeFlushExFW value) {
      super.set(value);
      lastFieldSet = FIELD_COUNT - 1;
      return this;
    }

    @Override
    public PgsqlNoticeFlushExFW build() {
      assert lastFieldSet == FIELD_COUNT - 1;
      lastFieldSet = -1;
      return super.build();
    }
  }
}
