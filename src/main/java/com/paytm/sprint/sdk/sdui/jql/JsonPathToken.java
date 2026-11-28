package com.paytm.sprint.sdk.sdui.jql;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "", "pathSoFar", "", "getPathSoFar", "()Ljava/lang/String;", "Root", "Key", "Index", "Wildcard", "Filter", "Func", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Filter;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Func;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Index;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Key;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Root;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Wildcard;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface JsonPathToken {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Filter;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "predicate", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "rawPredicate", "", "pathSoFar", "<init>", "(Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;Ljava/lang/String;Ljava/lang/String;)V", "getPredicate", "()Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "getRawPredicate", "()Ljava/lang/String;", "getPathSoFar", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Filter implements JsonPathToken {
        public static final int $stable = 8;
        private final String pathSoFar;
        private final JqlPredicate predicate;
        private final String rawPredicate;

        public Filter(JqlPredicate predicate, String rawPredicate, String pathSoFar) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            Intrinsics.checkNotNullParameter(rawPredicate, "rawPredicate");
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            this.predicate = predicate;
            this.rawPredicate = rawPredicate;
            this.pathSoFar = pathSoFar;
        }

        public static /* synthetic */ Filter copy$default(Filter filter, JqlPredicate jqlPredicate, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jqlPredicate = filter.predicate;
            }
            if ((i10 & 2) != 0) {
                str = filter.rawPredicate;
            }
            if ((i10 & 4) != 0) {
                str2 = filter.pathSoFar;
            }
            return filter.copy(jqlPredicate, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JqlPredicate getPredicate() {
            return this.predicate;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRawPredicate() {
            return this.rawPredicate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPathSoFar() {
            return this.pathSoFar;
        }

        public final Filter copy(JqlPredicate predicate, String rawPredicate, String pathSoFar) {
            Intrinsics.checkNotNullParameter(predicate, "predicate");
            Intrinsics.checkNotNullParameter(rawPredicate, "rawPredicate");
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            return new Filter(predicate, rawPredicate, pathSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Filter)) {
                return false;
            }
            Filter filter = (Filter) other;
            return Intrinsics.areEqual(this.predicate, filter.predicate) && Intrinsics.areEqual(this.rawPredicate, filter.rawPredicate) && Intrinsics.areEqual(this.pathSoFar, filter.pathSoFar);
        }

        @Override // com.paytm.sprint.sdk.sdui.jql.JsonPathToken
        public String getPathSoFar() {
            return this.pathSoFar;
        }

        public final JqlPredicate getPredicate() {
            return this.predicate;
        }

        public final String getRawPredicate() {
            return this.rawPredicate;
        }

        public int hashCode() {
            return (((this.predicate.hashCode() * 31) + this.rawPredicate.hashCode()) * 31) + this.pathSoFar.hashCode();
        }

        public String toString() {
            return "Filter(predicate=" + this.predicate + ", rawPredicate=" + this.rawPredicate + ", pathSoFar=" + this.pathSoFar + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Func;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "name", "", "pathSoFar", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getPathSoFar", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Func implements JsonPathToken {
        public static final int $stable = 0;
        private final String name;
        private final String pathSoFar;

        public Func(String name, String pathSoFar) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            this.name = name;
            this.pathSoFar = pathSoFar;
        }

        public static /* synthetic */ Func copy$default(Func func, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = func.name;
            }
            if ((i10 & 2) != 0) {
                str2 = func.pathSoFar;
            }
            return func.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPathSoFar() {
            return this.pathSoFar;
        }

        public final Func copy(String name, String pathSoFar) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            return new Func(name, pathSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Func)) {
                return false;
            }
            Func func = (Func) other;
            return Intrinsics.areEqual(this.name, func.name) && Intrinsics.areEqual(this.pathSoFar, func.pathSoFar);
        }

        public final String getName() {
            return this.name;
        }

        @Override // com.paytm.sprint.sdk.sdui.jql.JsonPathToken
        public String getPathSoFar() {
            return this.pathSoFar;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.pathSoFar.hashCode();
        }

        public String toString() {
            return "Func(name=" + this.name + ", pathSoFar=" + this.pathSoFar + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Index;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "index", "", "pathSoFar", "", "<init>", "(ILjava/lang/String;)V", "getIndex", "()I", "getPathSoFar", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Index implements JsonPathToken {
        public static final int $stable = 0;
        private final int index;
        private final String pathSoFar;

        public Index(int i10, String pathSoFar) {
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            this.index = i10;
            this.pathSoFar = pathSoFar;
        }

        public static /* synthetic */ Index copy$default(Index index, int i10, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = index.index;
            }
            if ((i11 & 2) != 0) {
                str = index.pathSoFar;
            }
            return index.copy(i10, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPathSoFar() {
            return this.pathSoFar;
        }

        public final Index copy(int index, String pathSoFar) {
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            return new Index(index, pathSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Index)) {
                return false;
            }
            Index index = (Index) other;
            return this.index == index.index && Intrinsics.areEqual(this.pathSoFar, index.pathSoFar);
        }

        public final int getIndex() {
            return this.index;
        }

        @Override // com.paytm.sprint.sdk.sdui.jql.JsonPathToken
        public String getPathSoFar() {
            return this.pathSoFar;
        }

        public int hashCode() {
            return (Integer.hashCode(this.index) * 31) + this.pathSoFar.hashCode();
        }

        public String toString() {
            return "Index(index=" + this.index + ", pathSoFar=" + this.pathSoFar + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Key;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "name", "", "pathSoFar", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getPathSoFar", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Key implements JsonPathToken {
        public static final int $stable = 0;
        private final String name;
        private final String pathSoFar;

        public Key(String name, String pathSoFar) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            this.name = name;
            this.pathSoFar = pathSoFar;
        }

        public static /* synthetic */ Key copy$default(Key key, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = key.name;
            }
            if ((i10 & 2) != 0) {
                str2 = key.pathSoFar;
            }
            return key.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPathSoFar() {
            return this.pathSoFar;
        }

        public final Key copy(String name, String pathSoFar) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            return new Key(name, pathSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.areEqual(this.name, key.name) && Intrinsics.areEqual(this.pathSoFar, key.pathSoFar);
        }

        public final String getName() {
            return this.name;
        }

        @Override // com.paytm.sprint.sdk.sdui.jql.JsonPathToken
        public String getPathSoFar() {
            return this.pathSoFar;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.pathSoFar.hashCode();
        }

        public String toString() {
            return "Key(name=" + this.name + ", pathSoFar=" + this.pathSoFar + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Root;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "pathSoFar", "", "<init>", "(Ljava/lang/String;)V", "getPathSoFar", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Root implements JsonPathToken {
        public static final int $stable = 0;
        private final String pathSoFar;

        public Root() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Root copy$default(Root root, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = root.pathSoFar;
            }
            return root.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPathSoFar() {
            return this.pathSoFar;
        }

        public final Root copy(String pathSoFar) {
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            return new Root(pathSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Root) && Intrinsics.areEqual(this.pathSoFar, ((Root) other).pathSoFar);
        }

        @Override // com.paytm.sprint.sdk.sdui.jql.JsonPathToken
        public String getPathSoFar() {
            return this.pathSoFar;
        }

        public int hashCode() {
            return this.pathSoFar.hashCode();
        }

        public String toString() {
            return "Root(pathSoFar=" + this.pathSoFar + ")";
        }

        public Root(String pathSoFar) {
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            this.pathSoFar = pathSoFar;
        }

        public /* synthetic */ Root(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? "$" : str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken$Wildcard;", "Lcom/paytm/sprint/sdk/sdui/jql/JsonPathToken;", "pathSoFar", "", "<init>", "(Ljava/lang/String;)V", "getPathSoFar", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Wildcard implements JsonPathToken {
        public static final int $stable = 0;
        private final String pathSoFar;

        public Wildcard(String pathSoFar) {
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            this.pathSoFar = pathSoFar;
        }

        public static /* synthetic */ Wildcard copy$default(Wildcard wildcard, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = wildcard.pathSoFar;
            }
            return wildcard.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPathSoFar() {
            return this.pathSoFar;
        }

        public final Wildcard copy(String pathSoFar) {
            Intrinsics.checkNotNullParameter(pathSoFar, "pathSoFar");
            return new Wildcard(pathSoFar);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Wildcard) && Intrinsics.areEqual(this.pathSoFar, ((Wildcard) other).pathSoFar);
        }

        @Override // com.paytm.sprint.sdk.sdui.jql.JsonPathToken
        public String getPathSoFar() {
            return this.pathSoFar;
        }

        public int hashCode() {
            return this.pathSoFar.hashCode();
        }

        public String toString() {
            return "Wildcard(pathSoFar=" + this.pathSoFar + ")";
        }
    }

    String getPathSoFar();
}
