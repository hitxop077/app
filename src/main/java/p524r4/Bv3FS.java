package p524r4;

import com.paytm.android.pd.tomobile.W7Cnq5;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Bv3FS extends Serializable {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Bv3FS {
        public static final int $stable = 0;
        private final PGzD6265.MY3jR item;

        public AAnYcst(PGzD6265.MY3jR item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        public static /* synthetic */ AAnYcst copy$default(AAnYcst aAnYcst, PGzD6265.MY3jR mY3jR, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                mY3jR = aAnYcst.item;
            }
            return aAnYcst.copy(mY3jR);
        }

        public final PGzD6265.MY3jR component1() {
            return this.item;
        }

        public final AAnYcst copy(PGzD6265.MY3jR item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new AAnYcst(item);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.item, ((AAnYcst) obj).item);
        }

        @Override // p524r4.Bv3FS
        public String getAvatarUrl() {
            String avatarUrl = this.item.getAvatarUrl();
            return avatarUrl == null ? "" : avatarUrl;
        }

        @Override // p524r4.Bv3FS
        public String getInitials() {
            return this.item.getInitial();
        }

        public final PGzD6265.MY3jR getItem() {
            return this.item;
        }

        @Override // p524r4.Bv3FS
        public String getName() {
            return this.item.getName();
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        @Override // p524r4.Bv3FS
        public boolean isFav() {
            return this.item.isFav();
        }

        public String toString() {
            return "Suggestion(item=" + this.item + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Bv3FS {
        public static final int $stable = 0;
        public static final C2213MY3jR Companion = new C2213MY3jR(null);
        private final String avatarUrl;
        private final String channelUrl;
        private final String customType;
        private final String initials;
        private final boolean isFav;
        private final String name;

        /* JADX INFO: renamed from: r4.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2213MY3jR {
            public /* synthetic */ C2213MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ MY3jR eLbhX59K(C2213MY3jR c2213MY3jR, p098d4.AAnYcst aAnYcst, String str, int i10, Object obj) {
                if ((i10 & 2) != 0) {
                    str = aAnYcst.uYRSwDm();
                }
                return c2213MY3jR.eszJ2B0a(aAnYcst, str);
            }

            public static /* synthetic */ MY3jR zDWsfFRp(C2213MY3jR c2213MY3jR, MPCChatChannel mPCChatChannel, String str, int i10, Object obj) {
                if ((i10 & 2) != 0) {
                    str = mPCChatChannel.channelName;
                }
                return c2213MY3jR.aXYSYCVY(mPCChatChannel, str);
            }

            public final MY3jR aXYSYCVY(MPCChatChannel channel, String name) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(name, "name");
                String str = channel.channelUrl;
                String str2 = channel.customType;
                String str3 = channel.channelImageUrl;
                if (str3 == null) {
                    str3 = "";
                }
                return new MY3jR(str, str2, name, str3, W7Cnq5.zPJpxWz(channel.channelName), channel.isPinned);
            }

            public final MY3jR eszJ2B0a(p098d4.AAnYcst item, String name) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(name, "name");
                String strAXYSYCVY = item.aXYSYCVY();
                String strZDWsfFRp = item.zDWsfFRp();
                String strOsx7Pl0E = item.osx7Pl0E();
                if (strOsx7Pl0E == null) {
                    strOsx7Pl0E = "";
                }
                return new MY3jR(strAXYSYCVY, strZDWsfFRp, name, strOsx7Pl0E, item.ivfTYNl(), item.eLbhX59K().isPinned);
            }

            public C2213MY3jR() {
            }
        }

        public MY3jR(String channelUrl, String customType, String name, String avatarUrl, String initials, boolean z10) {
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
            Intrinsics.checkNotNullParameter(initials, "initials");
            this.channelUrl = channelUrl;
            this.customType = customType;
            this.name = name;
            this.avatarUrl = avatarUrl;
            this.initials = initials;
            this.isFav = z10;
        }

        public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = mY3jR.channelUrl;
            }
            if ((i10 & 2) != 0) {
                str2 = mY3jR.customType;
            }
            if ((i10 & 4) != 0) {
                str3 = mY3jR.name;
            }
            if ((i10 & 8) != 0) {
                str4 = mY3jR.avatarUrl;
            }
            if ((i10 & 16) != 0) {
                str5 = mY3jR.initials;
            }
            if ((i10 & 32) != 0) {
                z10 = mY3jR.isFav;
            }
            String str6 = str5;
            boolean z11 = z10;
            return mY3jR.copy(str, str2, str3, str4, str6, z11);
        }

        public final String component1() {
            return this.channelUrl;
        }

        public final String component2() {
            return this.customType;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.avatarUrl;
        }

        public final String component5() {
            return this.initials;
        }

        public final boolean component6() {
            return this.isFav;
        }

        public final MY3jR copy(String channelUrl, String customType, String name, String avatarUrl, String initials, boolean z10) {
            Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
            Intrinsics.checkNotNullParameter(customType, "customType");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
            Intrinsics.checkNotNullParameter(initials, "initials");
            return new MY3jR(channelUrl, customType, name, avatarUrl, initials, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.channelUrl, mY3jR.channelUrl) && Intrinsics.areEqual(this.customType, mY3jR.customType) && Intrinsics.areEqual(this.name, mY3jR.name) && Intrinsics.areEqual(this.avatarUrl, mY3jR.avatarUrl) && Intrinsics.areEqual(this.initials, mY3jR.initials) && this.isFav == mY3jR.isFav;
        }

        @Override // p524r4.Bv3FS
        public String getAvatarUrl() {
            return this.avatarUrl;
        }

        public final String getChannelUrl() {
            return this.channelUrl;
        }

        public final String getCustomType() {
            return this.customType;
        }

        @Override // p524r4.Bv3FS
        public String getInitials() {
            return this.initials;
        }

        @Override // p524r4.Bv3FS
        public String getName() {
            return this.name;
        }

        public int hashCode() {
            return (((((((((this.channelUrl.hashCode() * 31) + this.customType.hashCode()) * 31) + this.name.hashCode()) * 31) + this.avatarUrl.hashCode()) * 31) + this.initials.hashCode()) * 31) + Boolean.hashCode(this.isFav);
        }

        @Override // p524r4.Bv3FS
        public boolean isFav() {
            return this.isFav;
        }

        public String toString() {
            return "Recent(channelUrl=" + this.channelUrl + ", customType=" + this.customType + ", name=" + this.name + ", avatarUrl=" + this.avatarUrl + ", initials=" + this.initials + ", isFav=" + this.isFav + ")";
        }
    }

    String getAvatarUrl();

    String getInitials();

    String getName();

    boolean isFav();
}
