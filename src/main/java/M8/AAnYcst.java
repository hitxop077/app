package M8;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.ppssdk.di.BankPPSNetworkModule;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements DVE5E {
    public final Lazy aXYSYCVY;
    public final Context eszJ2B0a;

    public AAnYcst(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: M8.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AAnYcst.eszJ2B0a();
            }
        });
    }

    public static final PBCommonNetworkCallBuilder eszJ2B0a() {
        return BankPPSNetworkModule.INSTANCE.provideRequestCommonNetworkCallBuilder();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    public final Boolean aXYSYCVY(String str) {
        boolean z10;
        Cursor cursorQuery;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Cursor cursorQuery2 = this.eszJ2B0a.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(str)), new String[]{"display_name", "_id"}, null, null, null);
        while (true) {
            if (cursorQuery2 == null || !cursorQuery2.moveToNext()) {
                break;
            }
            String string = cursorQuery2.getString(cursorQuery2.getColumnIndex("_id"));
            Intrinsics.checkNotNull(string);
            linkedHashSet.add(string);
        }
        if (cursorQuery2 != null) {
            cursorQuery2.close();
        }
        if (!linkedHashSet.isEmpty() && (cursorQuery = this.eszJ2B0a.getContentResolver().query(ContactsContract.RawContacts.CONTENT_URI, new String[]{PaytmDbTables$ContactLogColumns.CONTACT_ID}, "account_type= ?", new String[]{"com.whatsapp"}, null)) != null && cursorQuery.moveToNext()) {
            String string2 = cursorQuery.getString(0);
            cursorQuery.close();
            z10 = string2 != null;
        }
        return Boxing.boxBoolean(z10);
    }

    public final Object eLbhX59K(String str, ContinuationImpl continuationImpl) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept", "application/json");
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuationImpl), 1);
        vI3TfJlk.z3luKc();
        ((PBCommonNetworkCallBuilder) this.aXYSYCVY.getValue()).setContext(this.eszJ2B0a).setRequestHeaders(map).setUrl(str).setModel(new PUGL0nwi()).setPaytmBankCommonApiListener(new BCEZ1ax(vI3TfJlk, str, this)).build().performNetworkRequest();
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objSMxPLer;
    }
}
