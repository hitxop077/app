package net.one97.paytm.common.entity.passbook;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p289jd.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001\u001dB=\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder;", "", "Ljd/VI3TfJlk;", "uthInstrumentType", "", "limit", "", "fromTimestamp", "Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;", "txnIndicator", "", "txnTypeList", "<init>", "(Ljd/VI3TfJlk;Ljava/lang/Integer;Ljava/lang/Long;Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;Ljava/util/List;)V", "Ljd/VI3TfJlk;", "getUthInstrumentType", "()Ljd/VI3TfJlk;", "Ljava/lang/Integer;", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Long;", "getFromTimestamp", "()Ljava/lang/Long;", "Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;", "getTxnIndicator", "()Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;", "Ljava/util/List;", "getTxnTypeList", "()Ljava/util/List;", "Builder", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PTLUthQueryBuilder {
    private final Long fromTimestamp;
    private final Integer limit;
    private final PTLTxnIndicator txnIndicator;
    private final List<Integer> txnTypeList;
    private final VI3TfJlk uthInstrumentType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001f¨\u0006 "}, d2 = {"Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "", "<init>", "()V", "", "limit", "setLimit", "(I)Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "", "fromTimestamp", "setFromTimestamp", "(J)Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "Ljd/VI3TfJlk;", "uthInstrumentType", "setUTHInstrument", "(Ljd/VI3TfJlk;)Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;", "txnIndicator", "setTxnIndicator", "(Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;)Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "", "txnTypeList", "setTxnTypeList", "(Ljava/util/List;)Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder$Builder;", "Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder;", "build", "()Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder;", "Ljava/lang/Long;", "Ljava/lang/Integer;", "Ljd/VI3TfJlk;", "Lnet/one97/paytm/common/entity/passbook/PTLTxnIndicator;", "Ljava/util/List;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        public /* synthetic */ Long fromTimestamp;
        public /* synthetic */ Integer limit;
        public /* synthetic */ PTLTxnIndicator txnIndicator = PTLTxnIndicator.TXN_INDICATOR_DEBIT;
        public /* synthetic */ List<Integer> txnTypeList = CollectionsKt.emptyList();
        public /* synthetic */ VI3TfJlk uthInstrumentType;

        public final PTLUthQueryBuilder build() {
            return new PTLUthQueryBuilder(this.uthInstrumentType, this.limit, this.fromTimestamp, this.txnIndicator, this.txnTypeList, null);
        }

        public final Builder setFromTimestamp(long fromTimestamp) {
            this.fromTimestamp = Long.valueOf(fromTimestamp);
            return this;
        }

        public final Builder setLimit(int limit) {
            this.limit = Integer.valueOf(limit);
            return this;
        }

        public final Builder setTxnIndicator(PTLTxnIndicator txnIndicator) {
            Intrinsics.checkNotNullParameter(txnIndicator, "txnIndicator");
            this.txnIndicator = txnIndicator;
            return this;
        }

        public final Builder setTxnTypeList(List<Integer> txnTypeList) {
            Intrinsics.checkNotNullParameter(txnTypeList, "txnTypeList");
            this.txnTypeList = txnTypeList;
            return this;
        }

        public final Builder setUTHInstrument(VI3TfJlk uthInstrumentType) {
            Intrinsics.checkNotNullParameter(uthInstrumentType, "uthInstrumentType");
            this.uthInstrumentType = uthInstrumentType;
            return this;
        }
    }

    public /* synthetic */ PTLUthQueryBuilder(VI3TfJlk vI3TfJlk, Integer num, Long l10, PTLTxnIndicator pTLTxnIndicator, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(vI3TfJlk, num, l10, pTLTxnIndicator, list);
    }

    public final Long getFromTimestamp() {
        return this.fromTimestamp;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final PTLTxnIndicator getTxnIndicator() {
        return this.txnIndicator;
    }

    public final List<Integer> getTxnTypeList() {
        return this.txnTypeList;
    }

    public final VI3TfJlk getUthInstrumentType() {
        return this.uthInstrumentType;
    }

    private PTLUthQueryBuilder(VI3TfJlk vI3TfJlk, Integer num, Long l10, PTLTxnIndicator pTLTxnIndicator, List<Integer> list) {
        this.uthInstrumentType = vI3TfJlk;
        this.limit = num;
        this.fromTimestamp = l10;
        this.txnIndicator = pTLTxnIndicator;
        this.txnTypeList = list;
    }
}
