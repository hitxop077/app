package p038b4;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class MY3jR extends GestureDetector.SimpleOnGestureListener {
    public final AAnYcst njNibPNp;
    public static final C0759MY3jR vo5p9AUA = new C0759MY3jR(null);
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(RFQ3AA8 rfq3aa8);
    }

    /* JADX INFO: renamed from: b4.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0759MY3jR {
        public /* synthetic */ C0759MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0759MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    public MY3jR(AAnYcst swipeActionsListener) {
        Intrinsics.checkNotNullParameter(swipeActionsListener, "swipeActionsListener");
        this.njNibPNp = swipeActionsListener;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent e10, float f10, float f11) {
        Intrinsics.checkNotNullParameter(e10, "e2");
        if (motionEvent == null) {
            return false;
        }
        float y10 = e10.getY() - motionEvent.getY();
        float x10 = e10.getX() - motionEvent.getX();
        if (Math.abs(y10) > Math.abs(x10) * 0.75f) {
            if (y10 > 100.0f && Math.abs(f11) > 300.0f) {
                this.njNibPNp.eszJ2B0a(RFQ3AA8.TOP_TO_BOTTOM);
                return true;
            }
            if (y10 < -100.0f && Math.abs(f11) > 300.0f) {
                this.njNibPNp.eszJ2B0a(RFQ3AA8.BOTTOM_TO_TOP);
                return true;
            }
        } else if (Math.abs(x10) > Math.abs(y10) * 0.5f) {
            if (x10 > 100.0f && Math.abs(f10) > 300.0f) {
                this.njNibPNp.eszJ2B0a(RFQ3AA8.LEFT_TO_RIGHT);
                return true;
            }
            if (x10 < -100.0f && Math.abs(f10) > 300.0f) {
                this.njNibPNp.eszJ2B0a(RFQ3AA8.RIGHT_TO_LEFT);
                return true;
            }
        }
        return false;
    }
}
