package com.paytm.android.chat.data.db.room;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import com.paytm.android.chat.data.db.room.ChatDB;
import com.paytm.android.chat.data.db.room.dao.DuA2vx;
import com.paytm.android.chat.data.db.room.dao.FOuNY;
import com.paytm.android.chat.data.db.room.dao.Gyx10a;
import com.paytm.android.chat.data.db.room.dao.HTDmd;
import com.paytm.android.chat.data.db.room.dao.IJQvNt;
import com.paytm.android.chat.data.db.room.dao.KeEzd6Yp;
import com.paytm.android.chat.data.db.room.dao.PNhZ1c;
import com.paytm.android.chat.data.db.room.dao.SiyNFU;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p492q2.RFQ3AA8;
import p497q7.Lx1jI;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/paytm/android/chat/data/db/room/ChatDB;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Lcom/paytm/android/chat/data/db/room/dao/SiyNFU;", "wtGiK9b", "()Lcom/paytm/android/chat/data/db/room/dao/SiyNFU;", "Lcom/paytm/android/chat/data/db/room/dao/PNhZ1c;", "bsO5Vo", "()Lcom/paytm/android/chat/data/db/room/dao/PNhZ1c;", "Lcom/paytm/android/chat/data/db/room/dao/Gyx10a;", "n84TFkA9", "()Lcom/paytm/android/chat/data/db/room/dao/Gyx10a;", "Lcom/paytm/android/chat/data/db/room/dao/FOuNY;", "c1pvtY", "()Lcom/paytm/android/chat/data/db/room/dao/FOuNY;", "Lcom/paytm/android/chat/data/db/room/dao/KeEzd6Yp;", "jdF33N", "()Lcom/paytm/android/chat/data/db/room/dao/KeEzd6Yp;", "Lcom/paytm/android/chat/data/db/room/dao/MY3jR;", "eImdmIyv", "()Lcom/paytm/android/chat/data/db/room/dao/MY3jR;", "Lcom/paytm/android/chat/data/db/room/dao/HTDmd;", "sMxPLer", "()Lcom/paytm/android/chat/data/db/room/dao/HTDmd;", "Lcom/paytm/android/chat/data/db/room/dao/IJQvNt;", "eTQUrp", "()Lcom/paytm/android/chat/data/db/room/dao/IJQvNt;", "Lcom/paytm/android/chat/data/db/room/dao/DuA2vx;", "mK94T", "()Lcom/paytm/android/chat/data/db/room/dao/DuA2vx;", "eszJ2B0a", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ChatDB extends Qq2TyU2J {
    public static volatile ChatDB eLbhX59K;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int aXYSYCVY = 8;
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: q2.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(ChatDB.nyeBEo());
        }
    });

    /* JADX INFO: renamed from: com.paytm.android.chat.data.db.room.ChatDB$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {

        /* JADX INFO: renamed from: com.paytm.android.chat.data.db.room.ChatDB$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0940MY3jR extends Qq2TyU2J.AAnYcst {
            @Override // androidx.room.Qq2TyU2J.AAnYcst
            public void onOpen(AAnYcst connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                try {
                    Companion companion = ChatDB.INSTANCE;
                    companion.eLbhX59K();
                    MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + companion.eLbhX59K());
                } catch (Exception e10) {
                    e10.getMessage();
                    HicDZW.zDWsfFRp(e10);
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatDB aXYSYCVY(Context context) {
            ChatDB chatDB;
            Intrinsics.checkNotNullParameter(context, "context");
            ChatDB chatDB2 = ChatDB.eLbhX59K;
            if (chatDB2 != null) {
                return chatDB2;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Qq2TyU2J.MY3jR mY3jREszJ2B0a = H8UuVVi.eszJ2B0a(applicationContext, ChatDB.class, "chatDb.db");
                lf2n1xp.AAnYcst[] aAnYcstArrEszJ2B0a = RFQ3AA8.eszJ2B0a.eszJ2B0a();
                chatDB = (ChatDB) mY3jREszJ2B0a.aXYSYCVY((lf2n1xp.AAnYcst[]) Arrays.copyOf(aAnYcstArrEszJ2B0a, aAnYcstArrEszJ2B0a.length)).ivfTYNl().eszJ2B0a(new C0940MY3jR()).zDWsfFRp();
                ChatDB.eLbhX59K = chatDB;
            }
            return chatDB;
        }

        public final int eLbhX59K() {
            return ((Number) ChatDB.zDWsfFRp.getValue()).intValue();
        }

        public Companion() {
        }
    }

    public static final int nyeBEo() {
        return Lx1jI.iqeJCB();
    }

    public abstract PNhZ1c bsO5Vo();

    public abstract FOuNY c1pvtY();

    public abstract com.paytm.android.chat.data.db.room.dao.MY3jR eImdmIyv();

    public abstract IJQvNt eTQUrp();

    public abstract KeEzd6Yp jdF33N();

    public abstract DuA2vx mK94T();

    public abstract Gyx10a n84TFkA9();

    public abstract HTDmd sMxPLer();

    public abstract SiyNFU wtGiK9b();
}
