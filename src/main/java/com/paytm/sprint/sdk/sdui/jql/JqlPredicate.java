package com.paytm.sprint.sdk.sdui.jql;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "", "Compare", "InList", "IsEmpty", "Truthy", "And", "Or", "Not", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$And;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Compare;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$InList;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$IsEmpty;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Not;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Or;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Truthy;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface JqlPredicate {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$And;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", SFConstants.LEFT, SFConstants.RIGHT, "<init>", "(Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;)V", "getLeft", "()Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "getRight", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class And implements JqlPredicate {
        public static final int $stable = 0;
        private final JqlPredicate left;
        private final JqlPredicate right;

        public And(JqlPredicate left, JqlPredicate right) {
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(right, "right");
            this.left = left;
            this.right = right;
        }

        public static /* synthetic */ And copy$default(And and, JqlPredicate jqlPredicate, JqlPredicate jqlPredicate2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jqlPredicate = and.left;
            }
            if ((i10 & 2) != 0) {
                jqlPredicate2 = and.right;
            }
            return and.copy(jqlPredicate, jqlPredicate2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JqlPredicate getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JqlPredicate getRight() {
            return this.right;
        }

        public final And copy(JqlPredicate left, JqlPredicate right) {
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(right, "right");
            return new And(left, right);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof And)) {
                return false;
            }
            And and = (And) other;
            return Intrinsics.areEqual(this.left, and.left) && Intrinsics.areEqual(this.right, and.right);
        }

        public final JqlPredicate getLeft() {
            return this.left;
        }

        public final JqlPredicate getRight() {
            return this.right;
        }

        public int hashCode() {
            return (this.left.hashCode() * 31) + this.right.hashCode();
        }

        public String toString() {
            return "And(left=" + this.left + ", right=" + this.right + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Compare;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "path", "", "", "op", "literal", "Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral;)V", "getPath", "()Ljava/util/List;", "getOp", "()Ljava/lang/String;", "getLiteral", "()Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Compare implements JqlPredicate {
        public static final int $stable = 8;
        private final JqlLiteral literal;
        private final String op;
        private final List<String> path;

        public Compare(List<String> path, String op2, JqlLiteral literal) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(op2, "op");
            Intrinsics.checkNotNullParameter(literal, "literal");
            this.path = path;
            this.op = op2;
            this.literal = literal;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Compare copy$default(Compare compare, List list, String str, JqlLiteral jqlLiteral, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = compare.path;
            }
            if ((i10 & 2) != 0) {
                str = compare.op;
            }
            if ((i10 & 4) != 0) {
                jqlLiteral = compare.literal;
            }
            return compare.copy(list, str, jqlLiteral);
        }

        public final List<String> component1() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOp() {
            return this.op;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JqlLiteral getLiteral() {
            return this.literal;
        }

        public final Compare copy(List<String> path, String op2, JqlLiteral literal) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(op2, "op");
            Intrinsics.checkNotNullParameter(literal, "literal");
            return new Compare(path, op2, literal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Compare)) {
                return false;
            }
            Compare compare = (Compare) other;
            return Intrinsics.areEqual(this.path, compare.path) && Intrinsics.areEqual(this.op, compare.op) && Intrinsics.areEqual(this.literal, compare.literal);
        }

        public final JqlLiteral getLiteral() {
            return this.literal;
        }

        public final String getOp() {
            return this.op;
        }

        public final List<String> getPath() {
            return this.path;
        }

        public int hashCode() {
            return (((this.path.hashCode() * 31) + this.op.hashCode()) * 31) + this.literal.hashCode();
        }

        public String toString() {
            return "Compare(path=" + this.path + ", op=" + this.op + ", literal=" + this.literal + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$InList;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "path", "", "", "literals", "Lcom/paytm/sprint/sdk/sdui/jql/JqlLiteral;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getPath", "()Ljava/util/List;", "getLiterals", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InList implements JqlPredicate {
        public static final int $stable = 8;
        private final List<JqlLiteral> literals;
        private final List<String> path;

        /* JADX WARN: Multi-variable type inference failed */
        public InList(List<String> path, List<? extends JqlLiteral> literals) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(literals, "literals");
            this.path = path;
            this.literals = literals;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InList copy$default(InList inList, List list, List list2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = inList.path;
            }
            if ((i10 & 2) != 0) {
                list2 = inList.literals;
            }
            return inList.copy(list, list2);
        }

        public final List<String> component1() {
            return this.path;
        }

        public final List<JqlLiteral> component2() {
            return this.literals;
        }

        public final InList copy(List<String> path, List<? extends JqlLiteral> literals) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(literals, "literals");
            return new InList(path, literals);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InList)) {
                return false;
            }
            InList inList = (InList) other;
            return Intrinsics.areEqual(this.path, inList.path) && Intrinsics.areEqual(this.literals, inList.literals);
        }

        public final List<JqlLiteral> getLiterals() {
            return this.literals;
        }

        public final List<String> getPath() {
            return this.path;
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + this.literals.hashCode();
        }

        public String toString() {
            return "InList(path=" + this.path + ", literals=" + this.literals + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$IsEmpty;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "path", "", "", "<init>", "(Ljava/util/List;)V", "getPath", "()Ljava/util/List;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IsEmpty implements JqlPredicate {
        public static final int $stable = 8;
        private final List<String> path;

        public IsEmpty(List<String> path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IsEmpty copy$default(IsEmpty isEmpty, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = isEmpty.path;
            }
            return isEmpty.copy(list);
        }

        public final List<String> component1() {
            return this.path;
        }

        public final IsEmpty copy(List<String> path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new IsEmpty(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IsEmpty) && Intrinsics.areEqual(this.path, ((IsEmpty) other).path);
        }

        public final List<String> getPath() {
            return this.path;
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "IsEmpty(path=" + this.path + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0001HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Not;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "inner", "<init>", "(Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;)V", "getInner", "()Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Not implements JqlPredicate {
        public static final int $stable = 8;
        private final JqlPredicate inner;

        public Not(JqlPredicate inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            this.inner = inner;
        }

        public static /* synthetic */ Not copy$default(Not not, JqlPredicate jqlPredicate, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jqlPredicate = not.inner;
            }
            return not.copy(jqlPredicate);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JqlPredicate getInner() {
            return this.inner;
        }

        public final Not copy(JqlPredicate inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            return new Not(inner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Not) && Intrinsics.areEqual(this.inner, ((Not) other).inner);
        }

        public final JqlPredicate getInner() {
            return this.inner;
        }

        public int hashCode() {
            return this.inner.hashCode();
        }

        public String toString() {
            return "Not(inner=" + this.inner + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0001HÆ\u0003J\t\u0010\n\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Or;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", SFConstants.LEFT, SFConstants.RIGHT, "<init>", "(Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;)V", "getLeft", "()Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "getRight", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Or implements JqlPredicate {
        public static final int $stable = 0;
        private final JqlPredicate left;
        private final JqlPredicate right;

        public Or(JqlPredicate left, JqlPredicate right) {
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(right, "right");
            this.left = left;
            this.right = right;
        }

        public static /* synthetic */ Or copy$default(Or or2, JqlPredicate jqlPredicate, JqlPredicate jqlPredicate2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jqlPredicate = or2.left;
            }
            if ((i10 & 2) != 0) {
                jqlPredicate2 = or2.right;
            }
            return or2.copy(jqlPredicate, jqlPredicate2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final JqlPredicate getLeft() {
            return this.left;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final JqlPredicate getRight() {
            return this.right;
        }

        public final Or copy(JqlPredicate left, JqlPredicate right) {
            Intrinsics.checkNotNullParameter(left, "left");
            Intrinsics.checkNotNullParameter(right, "right");
            return new Or(left, right);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Or)) {
                return false;
            }
            Or or2 = (Or) other;
            return Intrinsics.areEqual(this.left, or2.left) && Intrinsics.areEqual(this.right, or2.right);
        }

        public final JqlPredicate getLeft() {
            return this.left;
        }

        public final JqlPredicate getRight() {
            return this.right;
        }

        public int hashCode() {
            return (this.left.hashCode() * 31) + this.right.hashCode();
        }

        public String toString() {
            return "Or(left=" + this.left + ", right=" + this.right + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate$Truthy;", "Lcom/paytm/sprint/sdk/sdui/jql/JqlPredicate;", "path", "", "", "<init>", "(Ljava/util/List;)V", "getPath", "()Ljava/util/List;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Truthy implements JqlPredicate {
        public static final int $stable = 8;
        private final List<String> path;

        public Truthy(List<String> path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Truthy copy$default(Truthy truthy, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = truthy.path;
            }
            return truthy.copy(list);
        }

        public final List<String> component1() {
            return this.path;
        }

        public final Truthy copy(List<String> path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new Truthy(path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Truthy) && Intrinsics.areEqual(this.path, ((Truthy) other).path);
        }

        public final List<String> getPath() {
            return this.path;
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "Truthy(path=" + this.path + ")";
        }
    }
}
