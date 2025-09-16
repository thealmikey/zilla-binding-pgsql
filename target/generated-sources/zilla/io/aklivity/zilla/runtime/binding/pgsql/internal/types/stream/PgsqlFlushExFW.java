// TODO: license
package io.aklivity.zilla.runtime.binding.pgsql.internal.types.stream;

import io.aklivity.zilla.runtime.binding.pgsql.internal.types.Flyweight;
import java.util.function.Consumer;
import org.agrona.BitUtil;
import org.agrona.DirectBuffer;
import org.agrona.MutableDirectBuffer;

public final class PgsqlFlushExFW extends Flyweight {
  private static final int FIELD_SIZE_COMPOSITE_ID = BitUtil.SIZE_OF_LONG;

  public static final int FIELD_OFFSET_COMPOSITE_ID = 0;

  private static final int FIELD_SIZE_TYPE_ID = BitUtil.SIZE_OF_INT;

  public static final int FIELD_OFFSET_TYPE_ID = FIELD_OFFSET_COMPOSITE_ID + FIELD_SIZE_COMPOSITE_ID;

  private static final int FIELD_SIZE_KIND = BitUtil.SIZE_OF_BYTE;

  private static final int FIELD_OFFSET_KIND = FIELD_OFFSET_TYPE_ID + FIELD_SIZE_TYPE_ID;

  public static final int KIND_CANCEL_REQUEST = 255;

  public static final int FIELD_OFFSET_CANCEL_REQUEST = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_TYPE = 84;

  public static final int FIELD_OFFSET_TYPE = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_COMPLETION = 67;

  public static final int FIELD_OFFSET_COMPLETION = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_ERROR = 69;

  public static final int FIELD_OFFSET_ERROR = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_NOTICE = 78;

  public static final int FIELD_OFFSET_NOTICE = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  public static final int KIND_READY = 90;

  public static final int FIELD_OFFSET_READY = FIELD_OFFSET_KIND + FIELD_SIZE_KIND;

  private PgsqlCancelRequestFlushExFW cancelRequestRO;

  private PgsqlTypeFlushExFW typeRO;

  private PgsqlCompletedFlushExFW completionRO;

  private PgsqlErrorFlushExFW errorRO;

  private PgsqlNoticeFlushExFW noticeRO;

  private PgsqlReadyFlushExFW readyRO;

  public int kind() {
    return buffer().getByte(offset() + FIELD_OFFSET_KIND) & 0xFF;
  }

  public long compositeId() {
    return buffer().getLong(offset() + FIELD_OFFSET_COMPOSITE_ID);
  }

  public int typeId() {
    return buffer().getInt(offset() + FIELD_OFFSET_TYPE_ID);
  }

  public PgsqlCancelRequestFlushExFW cancelRequest() {
    if (cancelRequestRO == null) {
      cancelRequestRO = new PgsqlCancelRequestFlushExFW();
    }
    return cancelRequestRO;
  }

  public PgsqlTypeFlushExFW type() {
    if (typeRO == null) {
      typeRO = new PgsqlTypeFlushExFW();
    }
    return typeRO;
  }

  public PgsqlCompletedFlushExFW completion() {
    if (completionRO == null) {
      completionRO = new PgsqlCompletedFlushExFW();
    }
    return completionRO;
  }

  public PgsqlErrorFlushExFW error() {
    if (errorRO == null) {
      errorRO = new PgsqlErrorFlushExFW();
    }
    return errorRO;
  }

  public PgsqlNoticeFlushExFW notice() {
    if (noticeRO == null) {
      noticeRO = new PgsqlNoticeFlushExFW();
    }
    return noticeRO;
  }

  public PgsqlReadyFlushExFW ready() {
    if (readyRO == null) {
      readyRO = new PgsqlReadyFlushExFW();
    }
    return readyRO;
  }

  @Override
  public PgsqlFlushExFW tryWrap(DirectBuffer buffer, int offset, int maxLimit) {
    if (super.tryWrap(buffer, offset, maxLimit) == null) {
      return null;
    }
    switch (kind()) {
      case KIND_CANCEL_REQUEST: {
        if (cancelRequest().tryWrap(buffer, offset + FIELD_OFFSET_CANCEL_REQUEST, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_TYPE: {
        if (type().tryWrap(buffer, offset + FIELD_OFFSET_TYPE, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_COMPLETION: {
        if (completion().tryWrap(buffer, offset + FIELD_OFFSET_COMPLETION, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_ERROR: {
        if (error().tryWrap(buffer, offset + FIELD_OFFSET_ERROR, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_NOTICE: {
        if (notice().tryWrap(buffer, offset + FIELD_OFFSET_NOTICE, maxLimit) == null) {
          return null;
        }
        break;
      }
      case KIND_READY: {
        if (ready().tryWrap(buffer, offset + FIELD_OFFSET_READY, maxLimit) == null) {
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
  public PgsqlFlushExFW wrap(DirectBuffer buffer, int offset, int maxLimit) {
    super.wrap(buffer, offset, maxLimit);
    switch (kind()) {
      case KIND_CANCEL_REQUEST: {
        cancelRequest().wrap(buffer, offset + FIELD_OFFSET_CANCEL_REQUEST, maxLimit);
        break;
      }
      case KIND_TYPE: {
        type().wrap(buffer, offset + FIELD_OFFSET_TYPE, maxLimit);
        break;
      }
      case KIND_COMPLETION: {
        completion().wrap(buffer, offset + FIELD_OFFSET_COMPLETION, maxLimit);
        break;
      }
      case KIND_ERROR: {
        error().wrap(buffer, offset + FIELD_OFFSET_ERROR, maxLimit);
        break;
      }
      case KIND_NOTICE: {
        notice().wrap(buffer, offset + FIELD_OFFSET_NOTICE, maxLimit);
        break;
      }
      case KIND_READY: {
        ready().wrap(buffer, offset + FIELD_OFFSET_READY, maxLimit);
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
      case KIND_CANCEL_REQUEST: {
        return cancelRequest().limit();
      }
      case KIND_TYPE: {
        return type().limit();
      }
      case KIND_COMPLETION: {
        return completion().limit();
      }
      case KIND_ERROR: {
        return error().limit();
      }
      case KIND_NOTICE: {
        return notice().limit();
      }
      case KIND_READY: {
        return ready().limit();
      }
      default: {
        return offset() + FIELD_OFFSET_TYPE_ID + FIELD_SIZE_TYPE_ID;
      }
    }
  }

  @Override
  public String toString() {
    switch (kind()) {
      case KIND_CANCEL_REQUEST: {
        return String.format("PGSQL_FLUSH_EX [compositeId=%d, typeId=%d, cancelRequest=%s]", compositeId(), typeId(), cancelRequest());
      }
      case KIND_TYPE: {
        return String.format("PGSQL_FLUSH_EX [compositeId=%d, typeId=%d, type=%s]", compositeId(), typeId(), type());
      }
      case KIND_COMPLETION: {
        return String.format("PGSQL_FLUSH_EX [compositeId=%d, typeId=%d, completion=%s]", compositeId(), typeId(), completion());
      }
      case KIND_ERROR: {
        return String.format("PGSQL_FLUSH_EX [compositeId=%d, typeId=%d, error=%s]", compositeId(), typeId(), error());
      }
      case KIND_NOTICE: {
        return String.format("PGSQL_FLUSH_EX [compositeId=%d, typeId=%d, notice=%s]", compositeId(), typeId(), notice());
      }
      case KIND_READY: {
        return String.format("PGSQL_FLUSH_EX [compositeId=%d, typeId=%d, ready=%s]", compositeId(), typeId(), ready());
      }
      default: {
        return String.format("PGSQL_FLUSH_EX [typeId=%d]", typeId());
      }
    }
  }

  public static final class Builder extends Flyweight.Builder<PgsqlFlushExFW> {
    private static final int INDEX_COMPOSITE_ID = 0;

    public static final long DEFAULT_COMPOSITE_ID = 0;

    private static final int INDEX_TYPE_ID = 1;

    private PgsqlCancelRequestFlushExFW.Builder cancelRequestRW;

    private PgsqlTypeFlushExFW.Builder typeRW;

    private PgsqlCompletedFlushExFW.Builder completionRW;

    private PgsqlErrorFlushExFW.Builder errorRW;

    private PgsqlNoticeFlushExFW.Builder noticeRW;

    private PgsqlReadyFlushExFW.Builder readyRW;

    private int lastFieldSet = -1;

    public Builder() {
      super(new PgsqlFlushExFW());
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

    private PgsqlCancelRequestFlushExFW.Builder cancelRequest() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (cancelRequestRW == null) {
        cancelRequestRW = new PgsqlCancelRequestFlushExFW.Builder();
      }
      return cancelRequestRW.wrap(buffer(), offset() + FIELD_OFFSET_CANCEL_REQUEST, newLimit);
    }

    public Builder cancelRequest(Consumer<PgsqlCancelRequestFlushExFW.Builder> mutator) {
      kind(KIND_CANCEL_REQUEST);
      PgsqlCancelRequestFlushExFW.Builder cancelRequest = cancelRequest();
      mutator.accept(cancelRequest);
      limit(cancelRequest.build().limit());
      return this;
    }

    public Builder cancelRequest(PgsqlCancelRequestFlushExFW field) {
      kind(KIND_CANCEL_REQUEST);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private PgsqlTypeFlushExFW.Builder type() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (typeRW == null) {
        typeRW = new PgsqlTypeFlushExFW.Builder();
      }
      return typeRW.wrap(buffer(), offset() + FIELD_OFFSET_TYPE, newLimit);
    }

    public Builder type(Consumer<PgsqlTypeFlushExFW.Builder> mutator) {
      kind(KIND_TYPE);
      PgsqlTypeFlushExFW.Builder type = type();
      mutator.accept(type);
      limit(type.build().limit());
      return this;
    }

    public Builder type(PgsqlTypeFlushExFW field) {
      kind(KIND_TYPE);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private PgsqlCompletedFlushExFW.Builder completion() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (completionRW == null) {
        completionRW = new PgsqlCompletedFlushExFW.Builder();
      }
      return completionRW.wrap(buffer(), offset() + FIELD_OFFSET_COMPLETION, newLimit);
    }

    public Builder completion(Consumer<PgsqlCompletedFlushExFW.Builder> mutator) {
      kind(KIND_COMPLETION);
      PgsqlCompletedFlushExFW.Builder completion = completion();
      mutator.accept(completion);
      limit(completion.build().limit());
      return this;
    }

    public Builder completion(PgsqlCompletedFlushExFW field) {
      kind(KIND_COMPLETION);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private PgsqlErrorFlushExFW.Builder error() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (errorRW == null) {
        errorRW = new PgsqlErrorFlushExFW.Builder();
      }
      return errorRW.wrap(buffer(), offset() + FIELD_OFFSET_ERROR, newLimit);
    }

    public Builder error(Consumer<PgsqlErrorFlushExFW.Builder> mutator) {
      kind(KIND_ERROR);
      PgsqlErrorFlushExFW.Builder error = error();
      mutator.accept(error);
      limit(error.build().limit());
      return this;
    }

    public Builder error(PgsqlErrorFlushExFW field) {
      kind(KIND_ERROR);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private PgsqlNoticeFlushExFW.Builder notice() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (noticeRW == null) {
        noticeRW = new PgsqlNoticeFlushExFW.Builder();
      }
      return noticeRW.wrap(buffer(), offset() + FIELD_OFFSET_NOTICE, newLimit);
    }

    public Builder notice(Consumer<PgsqlNoticeFlushExFW.Builder> mutator) {
      kind(KIND_NOTICE);
      PgsqlNoticeFlushExFW.Builder notice = notice();
      mutator.accept(notice);
      limit(notice.build().limit());
      return this;
    }

    public Builder notice(PgsqlNoticeFlushExFW field) {
      kind(KIND_NOTICE);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    private PgsqlReadyFlushExFW.Builder ready() {
      int newLimit = maxLimit();
      checkLimit(newLimit, maxLimit());
      if (readyRW == null) {
        readyRW = new PgsqlReadyFlushExFW.Builder();
      }
      return readyRW.wrap(buffer(), offset() + FIELD_OFFSET_READY, newLimit);
    }

    public Builder ready(Consumer<PgsqlReadyFlushExFW.Builder> mutator) {
      kind(KIND_READY);
      PgsqlReadyFlushExFW.Builder ready = ready();
      mutator.accept(ready);
      limit(ready.build().limit());
      return this;
    }

    public Builder ready(PgsqlReadyFlushExFW field) {
      kind(KIND_READY);
      int newLimit = limit() + field.sizeof();
      checkLimit(newLimit, maxLimit());
      buffer().putBytes(limit(), field.buffer(), field.offset(), field.sizeof());
      limit(newLimit);
      return this;
    }

    @Override
    public PgsqlFlushExFW build() {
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
