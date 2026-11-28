package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRPGToken;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class KsLopZ extends p497q7.VVpVRy {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(long j10) {
            if (PassbookHelper.getImplListener().getApplicationContext() == null) {
                return;
            }
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            aZpXlk8.rjljd6i(applicationContext, "wallet_token_expire=", j10, true);
        }

        public final void eLbhX59K(String str) {
            if (PassbookHelper.getImplListener().getApplicationContext() == null) {
                return;
            }
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            aZpXlk8.zPJpxWz(applicationContext, "resource_owner_id", str, true);
        }

        public final String eszJ2B0a(PBPGTokenList tokenList) {
            long expires;
            List listEmptyList;
            Intrinsics.checkNotNullParameter(tokenList, "tokenList");
            ArrayList<CJRPGToken> pGTokenList = tokenList.getPGTokenList();
            String token = null;
            if (pGTokenList == null) {
                return null;
            }
            int size = pGTokenList.size();
            String resourceOwnerId = null;
            for (int i10 = 0; i10 < size; i10++) {
                CJRPGToken cJRPGToken = pGTokenList.get(i10);
                Intrinsics.checkNotNullExpressionValue(cJRPGToken, "get(...)");
                CJRPGToken cJRPGToken2 = cJRPGToken;
                String scopes = cJRPGToken2.getScopes();
                Intrinsics.checkNotNullExpressionValue(scopes, "getScopes(...)");
                List<String> listSplit = new Regex(",").split(scopes, 0);
                if (listSplit.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listEmptyList = CollectionsKt.emptyList();
                        break;
                    }
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
                int length = strArr.length;
                for (int i11 = 0; i11 < length; i11++) {
                    if (!TextUtils.isEmpty(strArr[i11]) && StringsKt.equals(strArr[i11], "wallet", true)) {
                        token = cJRPGToken2.getToken();
                        expires = cJRPGToken2.getExpires();
                        aXYSYCVY(expires);
                        zDWsfFRp(token);
                        eLbhX59K(resourceOwnerId);
                        return token;
                    }
                }
                if (resourceOwnerId == null) {
                    resourceOwnerId = cJRPGToken2.getResourceOwnerId();
                }
            }
            expires = 0;
            aXYSYCVY(expires);
            zDWsfFRp(token);
            eLbhX59K(resourceOwnerId);
            return token;
        }

        public final void zDWsfFRp(String str) {
            if (PassbookHelper.getImplListener().getApplicationContext() == null) {
                return;
            }
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            aZpXlk8.zPJpxWz(applicationContext, "wallet_sso_token=", str, true);
        }

        public MY3jR() {
        }
    }
}
