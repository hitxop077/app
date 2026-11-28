package com.paytmbank.walletnew;

import android.content.Context;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GSI43m {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public int aXYSYCVY;
    public int eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public Integer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: com.paytmbank.walletnew.GSI43m$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1282MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[PassbookType.values().length];
                try {
                    iArr[PassbookType.FOOD_WALLET.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PassbookType.GIFT_CARDS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PassbookType.TOLL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PassbookType.ALLOWALANCE_WALLET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PassbookType.FUEL_WALLET.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PassbookType.COMMUNICATION_WALLET.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[PassbookType.LOYALTY_WALLET.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[PassbookType.LOYALTY_WALLET_TYPE_7.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[PassbookType.PAYTM_COINS.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                eszJ2B0a = iArr;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GSI43m eszJ2B0a(CJRSubWallet subWallet) {
            Intrinsics.checkNotNullParameter(subWallet, "subWallet");
            PassbookType passbookTypeByWalletType = PassbookType.getPassbookTypeByWalletType(subWallet);
            switch (passbookTypeByWalletType == null ? -1 : C1282MY3jR.eszJ2B0a[passbookTypeByWalletType.ordinal()]) {
                case 1:
                    return new N0jOfTs();
                case 2:
                    return new Y76znnd4();
                case 3:
                    return new Rm1daV();
                case 4:
                    return new PGzD6265();
                case 5:
                    return new Jw844();
                case 6:
                    return new ItX6BnZf();
                case 7:
                case 8:
                    if (subWallet.getMSubWalletType() == 7 && subWallet.getMIssuerId() != null) {
                        String mIssuerId = subWallet.getMIssuerId();
                        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
                        if (StringsKt.equals(mIssuerId, applicationContext != null ? applicationContext.getString(KOcix7AQ.wallet_passbook_gamepind_wallet_issuer_id) : null, true)) {
                            return new ZTkvew3();
                        }
                    }
                    return new MA7Mj();
                case 9:
                    return new XR9Xco();
                default:
                    return null;
            }
        }

        public MY3jR() {
        }
    }

    public GSI43m(int i10, int i11, int i12, Integer num, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = num;
        this.ivfTYNl = i13;
    }

    public String aXYSYCVY(Context context, String... placeholderString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placeholderString, "placeholderString");
        int i10 = this.eLbhX59K;
        String str = placeholderString[0];
        String string = context.getString(i10, str, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
