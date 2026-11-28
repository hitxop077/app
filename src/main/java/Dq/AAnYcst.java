package Dq;

import android.os.Handler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p724xq.LNd998w;
import p724xq.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends Cq.MY3jR {
    public boolean aXYSYCVY;
    public Handler eLbhX59K;
    public final Runnable zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ JSONArray eszJ2B0a;

        public MY3jR(JSONArray jSONArray, AAnYcst aAnYcst) {
            this.eszJ2B0a = jSONArray;
            this.aXYSYCVY = aAnYcst;
        }

        @Override // p724xq.LNd998w
        public void aXYSYCVY() throws JSONException {
            ArrayList arrayList = new ArrayList(this.eszJ2B0a.length());
            int length = this.eszJ2B0a.length() - 1;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    Object obj = this.eszJ2B0a.get(i10);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    arrayList.add(Long.valueOf(((JSONObject) obj).optLong("eventid")));
                    this.eszJ2B0a.get(i10).toString();
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            this.aXYSYCVY.eszJ2B0a().eLbhX59K(arrayList);
            RFQ3AA8.eszJ2B0a.aXYSYCVY("Response.Success");
        }

        @Override // p724xq.LNd998w
        public void eszJ2B0a() {
            RFQ3AA8.eszJ2B0a.aXYSYCVY("Response.Failure");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(Aq.MY3jR persistenceStrategy) {
        super(persistenceStrategy);
        Intrinsics.checkNotNullParameter(persistenceStrategy, "persistenceStrategy");
        this.zDWsfFRp = new Runnable() { // from class: Dq.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AAnYcst.oZ7qYn(this.njNibPNp);
            }
        };
    }

    public static final void oZ7qYn(AAnYcst this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        rfq3aa8.aXYSYCVY("inside runnable");
        if (this$0.aXYSYCVY) {
            rfq3aa8.aXYSYCVY("rescheduled");
            this$0.dUI84();
        } else {
            rfq3aa8.aXYSYCVY("TimeBase based push");
            this$0.ivfTYNl(true);
        }
    }

    @Override // Cq.MY3jR
    public void aXYSYCVY(p782zq.AAnYcst event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.aXYSYCVY(event);
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        rfq3aa8.aXYSYCVY("PushEvent, size = " + eszJ2B0a().size());
        if (osx7Pl0E()) {
            rfq3aa8.aXYSYCVY("SizeBasedPush, size = " + eszJ2B0a().size());
            if (this.aXYSYCVY) {
                return;
            }
            ivfTYNl(true);
        }
    }

    public final void dUI84() {
        Handler handler = this.eLbhX59K;
        if (handler != null) {
            handler.removeCallbacks(this.zDWsfFRp);
        }
        Handler handler2 = this.eLbhX59K;
        if (handler2 != null) {
            handler2.postDelayed(this.zDWsfFRp, p724xq.AAnYcst.eszJ2B0a.aXYSYCVY());
        }
    }

    @Override // Cq.MY3jR
    public void eLbhX59K(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.eLbhX59K = handler;
        RFQ3AA8.eszJ2B0a.aXYSYCVY("rescheduled first");
        dUI84();
    }

    public void ivfTYNl(boolean z10) {
        if (z10) {
            ArrayList arrayListEszJ2B0a = eszJ2B0a().eszJ2B0a();
            this.aXYSYCVY = true;
            JSONArray[] jSONArrayArrEszJ2B0a = p724xq.MY3jR.eszJ2B0a.eszJ2B0a(arrayListEszJ2B0a, p724xq.AAnYcst.eszJ2B0a.eszJ2B0a(), new Aq.RFQ3AA8());
            RFQ3AA8.eszJ2B0a.aXYSYCVY("forcePush, collection=" + arrayListEszJ2B0a.size() + " and batchArray = " + jSONArrayArrEszJ2B0a.length);
            int length = jSONArrayArrEszJ2B0a.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                JSONArray jSONArray = jSONArrayArrEszJ2B0a[i11];
                p724xq.AAnYcst.eszJ2B0a.zDWsfFRp(jSONArray, new MY3jR(jSONArray, this));
                i10++;
                RFQ3AA8.eszJ2B0a.aXYSYCVY("forcePush, batch=" + i10 + " and elementSize = " + jSONArray.length());
            }
            this.aXYSYCVY = false;
            dUI84();
            RFQ3AA8.eszJ2B0a.aXYSYCVY("rescheduled forcePush");
        }
    }

    public final boolean osx7Pl0E() {
        return eszJ2B0a().size() > p724xq.AAnYcst.eszJ2B0a.eszJ2B0a();
    }
}
