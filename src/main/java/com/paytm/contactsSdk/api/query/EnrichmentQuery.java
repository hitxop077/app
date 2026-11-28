package com.paytm.contactsSdk.api.query;

import Jk.lHPv.dmEsJK;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J%\u0010\u0012\u001a\u00020\u00102\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0006j\b\u0012\u0004\u0012\u00020\u0001`\bH\u0000¢\u0006\u0002\b\u0014J%\u0010\u0015\u001a\u00020\u00102\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0006j\b\u0012\u0004\u0012\u00020\u0001`\bH\u0000¢\u0006\u0002\b\u0016J%\u0010\u0017\u001a\u00020\u00102\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0006j\b\u0012\u0004\u0012\u00020\u0001`\bH\u0000¢\u0006\u0002\b\u0018J\b\u0010\u0019\u001a\u00020\u0010H\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/paytm/contactsSdk/api/query/EnrichmentQuery;", "", "builder", "Lcom/paytm/contactsSdk/api/query/EnrichmentQuery$Builder;", "(Lcom/paytm/contactsSdk/api/query/EnrichmentQuery$Builder;)V", "andArray", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "isConditionalQuery", "", "isConditionalQuery$contacts_sdk_release", "()Z", "notArray", "orArray", Item.KEY_TAG, "", "kotlin.jvm.PlatformType", "andQuery", "args", "andQuery$contacts_sdk_release", "notQuery", "notQuery$contacts_sdk_release", "orQuery", "orQuery$contacts_sdk_release", "toString", "Builder", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EnrichmentQuery {
    private final ArrayList<Long> andArray;
    private final boolean isConditionalQuery;
    private final ArrayList<Long> notArray;
    private final ArrayList<Long> orArray;
    private final String tag;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0007J\u0006\u0010\u0018\u001a\u00020\u0019J.\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0007J.\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0005H\u0007R$\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/paytm/contactsSdk/api/query/EnrichmentQuery$Builder;", "", "()V", "andArray", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getAndArray$contacts_sdk_release", "()Ljava/util/ArrayList;", "isConditionalQuery", "", "isConditionalQuery$contacts_sdk_release", "()Z", "setConditionalQuery$contacts_sdk_release", "(Z)V", "notArray", "getNotArray$contacts_sdk_release", "orArray", "getOrArray$contacts_sdk_release", "and", "col_0", "col_1", "col_2", "col_3", "build", "Lcom/paytm/contactsSdk/api/query/EnrichmentQuery;", "not", "or", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        private boolean isConditionalQuery;
        private final ArrayList<Long> andArray = CollectionsKt.arrayListOf(0L, 0L, 0L, 0L);
        private final ArrayList<Long> orArray = CollectionsKt.arrayListOf(0L, 0L, 0L, 0L);
        private final ArrayList<Long> notArray = CollectionsKt.arrayListOf(0L, 0L, 0L, 0L);

        public static /* synthetic */ Builder and$default(Builder builder, long j10, long j11, long j12, long j13, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j11 = 0;
            }
            if ((i10 & 4) != 0) {
                j12 = 0;
            }
            if ((i10 & 8) != 0) {
                j13 = 0;
            }
            return builder.and(j10, j11, j12, j13);
        }

        public static /* synthetic */ Builder not$default(Builder builder, long j10, long j11, long j12, long j13, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j11 = 0;
            }
            if ((i10 & 4) != 0) {
                j12 = 0;
            }
            if ((i10 & 8) != 0) {
                j13 = 0;
            }
            return builder.not(j10, j11, j12, j13);
        }

        public static /* synthetic */ Builder or$default(Builder builder, long j10, long j11, long j12, long j13, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j11 = 0;
            }
            if ((i10 & 4) != 0) {
                j12 = 0;
            }
            if ((i10 & 8) != 0) {
                j13 = 0;
            }
            return builder.or(j10, j11, j12, j13);
        }

        public final Builder and(long j10) {
            return and$default(this, j10, 0L, 0L, 0L, 14, null);
        }

        public final EnrichmentQuery build() {
            return new EnrichmentQuery(this, null);
        }

        public final ArrayList<Long> getAndArray$contacts_sdk_release() {
            return this.andArray;
        }

        public final ArrayList<Long> getNotArray$contacts_sdk_release() {
            return this.notArray;
        }

        public final ArrayList<Long> getOrArray$contacts_sdk_release() {
            return this.orArray;
        }

        /* JADX INFO: renamed from: isConditionalQuery$contacts_sdk_release, reason: from getter */
        public final boolean getIsConditionalQuery() {
            return this.isConditionalQuery;
        }

        public final Builder not(long j10) {
            return not$default(this, j10, 0L, 0L, 0L, 14, null);
        }

        public final Builder or(long j10) {
            return or$default(this, j10, 0L, 0L, 0L, 14, null);
        }

        public final void setConditionalQuery$contacts_sdk_release(boolean z10) {
            this.isConditionalQuery = z10;
        }

        public final Builder and(long j10, long j11) {
            return and$default(this, j10, j11, 0L, 0L, 12, null);
        }

        public final Builder not(long j10, long j11) {
            return not$default(this, j10, j11, 0L, 0L, 12, null);
        }

        public final Builder or(long j10, long j11) {
            return or$default(this, j10, j11, 0L, 0L, 12, null);
        }

        public final Builder and(long j10, long j11, long j12) {
            return and$default(this, j10, j11, j12, 0L, 8, null);
        }

        public final Builder not(long j10, long j11, long j12) {
            return not$default(this, j10, j11, j12, 0L, 8, null);
        }

        public final Builder or(long j10, long j11, long j12) {
            return or$default(this, j10, j11, j12, 0L, 8, null);
        }

        public final Builder and(long col_0, long col_1, long col_2, long col_3) {
            this.isConditionalQuery = true;
            this.andArray.set(0, Long.valueOf(col_0));
            this.andArray.set(1, Long.valueOf(col_1));
            this.andArray.set(2, Long.valueOf(col_2));
            this.andArray.set(3, Long.valueOf(col_3));
            return this;
        }

        public final Builder not(long col_0, long col_1, long col_2, long col_3) {
            this.isConditionalQuery = true;
            this.notArray.set(0, Long.valueOf(col_0));
            this.notArray.set(1, Long.valueOf(col_1));
            this.notArray.set(2, Long.valueOf(col_2));
            this.notArray.set(3, Long.valueOf(col_3));
            return this;
        }

        public final Builder or(long col_0, long col_1, long col_2, long col_3) {
            this.isConditionalQuery = true;
            this.orArray.set(0, Long.valueOf(col_0));
            this.orArray.set(1, Long.valueOf(col_1));
            this.orArray.set(2, Long.valueOf(col_2));
            this.orArray.set(3, Long.valueOf(col_3));
            return this;
        }
    }

    public /* synthetic */ EnrichmentQuery(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    public final String andQuery$contacts_sdk_release(ArrayList<Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String str = "";
        for (int i10 = 0; i10 < 4; i10++) {
            if (str.length() > 0) {
                str = str + " AND ";
            }
            str = str + "enrichmentBitCodeCol_" + i10 + " & ? = ?";
            args.add(this.andArray.get(i10));
            args.add(this.andArray.get(i10));
        }
        return "(" + str + ")";
    }

    /* JADX INFO: renamed from: isConditionalQuery$contacts_sdk_release, reason: from getter */
    public final boolean getIsConditionalQuery() {
        return this.isConditionalQuery;
    }

    public final String notQuery$contacts_sdk_release(ArrayList<Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String str = "";
        for (int i10 = 0; i10 < 4; i10++) {
            if (str.length() > 0) {
                str = str + " AND ";
            }
            str = str + "enrichmentBitCodeCol_" + i10 + " & ? = 0";
            args.add(this.notArray.get(i10));
        }
        return "(" + str + ")";
    }

    public final String orQuery$contacts_sdk_release(ArrayList<Object> args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String str = "";
        for (int i10 = 0; i10 < 4; i10++) {
            if (str.length() > 0) {
                str = str + " OR ";
            }
            str = str + "enrichmentBitCodeCol_" + i10 + " & ? != 0";
            args.add(this.orArray.get(i10));
        }
        return "(" + str + ")";
    }

    private EnrichmentQuery(Builder builder) {
        this.tag = "EnrichmentQuery";
        ArrayList<Long> andArray$contacts_sdk_release = builder.getAndArray$contacts_sdk_release();
        this.andArray = andArray$contacts_sdk_release;
        ArrayList<Long> orArray$contacts_sdk_release = builder.getOrArray$contacts_sdk_release();
        this.orArray = orArray$contacts_sdk_release;
        ArrayList<Long> notArray$contacts_sdk_release = builder.getNotArray$contacts_sdk_release();
        this.notArray = notArray$contacts_sdk_release;
        this.isConditionalQuery = builder.getIsConditionalQuery();
        Objects.toString(andArray$contacts_sdk_release);
        Objects.toString(orArray$contacts_sdk_release);
        Objects.toString(notArray$contacts_sdk_release);
    }

    public String toString() {
        return dmEsJK.ssFDNNe + this.andArray + ", orArray=" + this.orArray + ", notArray=" + this.notArray + ")";
    }
}
