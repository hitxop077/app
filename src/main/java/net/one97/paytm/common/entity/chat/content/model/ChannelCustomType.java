package net.one97.paytm.common.entity.chat.content.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00142\u00020\u0001:\u0007\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0017\b\u0004\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "types", "", "", "<init>", "(Ljava/util/Set;)V", "getTypes", "()Ljava/util/Set;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "Customer", "Merchant", "Bank", "UPI", "Custom", "Companion", "Types", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Bank;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Custom;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Customer;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Merchant;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$UPI;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ChannelCustomType implements IJRDataModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Set<String> types;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Bank;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Bank extends ChannelCustomType {
        public static final Bank INSTANCE = new Bank();

        private Bank() {
            super(SetsKt.setOf(Types.P2BK.BANK), null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Companion;", "", "<init>", "()V", "custom", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Custom;", "types", "", "", "([Ljava/lang/String;)Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Custom;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Custom custom(String... types) {
            Intrinsics.checkNotNullParameter(types, "types");
            return new Custom(ArraysKt.toSet(types));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Custom;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "types", "", "", "<init>", "(Ljava/util/Set;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Custom extends ChannelCustomType {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(Set<String> types) {
            super(types, null);
            Intrinsics.checkNotNullParameter(types, "types");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Customer;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Customer extends ChannelCustomType {
        public static final Customer INSTANCE = new Customer();

        private Customer() {
            super(SetsKt.setOf(Types.P2P.USER), null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Merchant;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Merchant extends ChannelCustomType {
        public static final Merchant INSTANCE = new Merchant();

        private Merchant() {
            super(SetsKt.setOf((Object[]) new String[]{Types.P2P.MERCHANT, Types.P2C.STORE}), null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Types;", "", "<init>", "()V", "P2P", "P2C", "P2BK", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Types {
        public static final Types INSTANCE = new Types();

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Types$P2BK;", "", "<init>", "()V", SDKConstants.TYPE_BANK, "", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class P2BK {
            public static final String BANK = "p2bk::bank";
            public static final P2BK INSTANCE = new P2BK();

            private P2BK() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Types$P2C;", "", "<init>", "()V", "STORE", "", "VPA", "VPAM", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class P2C {
            public static final P2C INSTANCE = new P2C();
            public static final String STORE = "p2c::store";
            public static final String VPA = "p2c::vpa";
            public static final String VPAM = "p2c::vpam";

            private P2C() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$Types$P2P;", "", "<init>", "()V", SFMiYa.SUBSCRIPTION_TYPE_USER, "", "MERCHANT", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class P2P {
            public static final P2P INSTANCE = new P2P();
            public static final String MERCHANT = "p2p::merchant";
            public static final String USER = "p2p::user";

            private P2P() {
            }
        }

        private Types() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType$UPI;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "<init>", "()V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class UPI extends ChannelCustomType {
        public static final UPI INSTANCE = new UPI();

        private UPI() {
            super(SetsKt.setOf((Object[]) new String[]{Types.P2C.VPA, Types.P2C.VPAM}), null);
        }
    }

    public /* synthetic */ ChannelCustomType(Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(set);
    }

    @JvmStatic
    public static final Custom custom(String... strArr) {
        return INSTANCE.custom(strArr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChannelCustomType) && Intrinsics.areEqual(this.types, ((ChannelCustomType) other).types);
    }

    public final Set<String> getTypes() {
        return this.types;
    }

    public int hashCode() {
        return this.types.hashCode();
    }

    private ChannelCustomType(Set<String> set) {
        this.types = set;
    }
}
