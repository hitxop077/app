package p125e2;

import android.text.Editable;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.RoboTextView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p186g2.Bv3FS;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class GU39Hcg {
    public Bv3FS aXYSYCVY;
    public Bv3FS.AAnYcst eLbhX59K;
    public final XbU7b eszJ2B0a;

    public GU39Hcg(XbU7b bottomScrollView) {
        Intrinsics.checkNotNullParameter(bottomScrollView, "bottomScrollView");
        this.eszJ2B0a = bottomScrollView;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0039  */
    public final void aXYSYCVY(List split, String totalMembersText, String membersEditedDescriptionText, String textSelectionOption) {
        boolean z10;
        Intrinsics.checkNotNullParameter(split, "split");
        Intrinsics.checkNotNullParameter(totalMembersText, "totalMembersText");
        Intrinsics.checkNotNullParameter(membersEditedDescriptionText, "membersEditedDescriptionText");
        Intrinsics.checkNotNullParameter(textSelectionOption, "textSelectionOption");
        boolean zIsEmpty = split.isEmpty();
        XbU7b xbU7b = this.eszJ2B0a;
        RoboTextView roboTextViewSMxPLer = xbU7b.sMxPLer();
        if (zIsEmpty) {
            z10 = false;
        } else {
            Editable text = xbU7b.q1ORKN().getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        roboTextViewSMxPLer.setVisibility(z10 ? 0 : 8);
        xbU7b.uYRSwDm().setVisibility(zIsEmpty ? 0 : 8);
        xbU7b.uTIfLNK0().setVisibility(zIsEmpty ? 0 : 8);
        xbU7b.oyaOvpOs().setVisibility(zIsEmpty ? 0 : 8);
        xbU7b.yxejkub().setVisibility(zIsEmpty ? 8 : 0);
        if (!zIsEmpty) {
            xbU7b.c1pvtY().setText(totalMembersText);
            xbU7b.jAM6dcNA().setText(membersEditedDescriptionText);
            xbU7b.sMxPLer().setText(textSelectionOption);
        }
        Bv3FS bv3FS = this.aXYSYCVY;
        if (bv3FS != null) {
            if (bv3FS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupMemberAdapter");
                bv3FS = null;
            }
            bv3FS.submitList(CollectionsKt.sorted(split));
        }
    }

    public final void eLbhX59K(Bv3FS.AAnYcst aAnYcst) {
        this.eLbhX59K = aAnYcst;
    }

    public final void eszJ2B0a(U080F u080f, String str) {
        if (u080f != null) {
            Bv3FS bv3FS = new Bv3FS(str, Bv3FS.RFQ3AA8.SPLIT_SCREEN);
            this.aXYSYCVY = bv3FS;
            bv3FS.mTWLV(this.eLbhX59K);
            XbU7b xbU7b = this.eszJ2B0a;
            Bv3FS bv3FS2 = null;
            xbU7b.yxejkub().setItemAnimator(null);
            RecyclerView recyclerViewYxejkub = xbU7b.yxejkub();
            Bv3FS bv3FS3 = this.aXYSYCVY;
            if (bv3FS3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("groupMemberAdapter");
            } else {
                bv3FS2 = bv3FS3;
            }
            recyclerViewYxejkub.setAdapter(bv3FS2);
        }
    }
}
