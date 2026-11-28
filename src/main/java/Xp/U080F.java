package Xp;

import Cb.FjjWA4N;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@p739yb.SFMiYa
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\"#B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b \u0010\u001a\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"LXp/U080F;", "", "", "seen0", "LXp/SFMiYa;", "campaign", "LXp/NUIvmoc;", "game", "LCb/FjjWA4N;", "serializationConstructorMarker", "<init>", "(ILXp/SFMiYa;LXp/NUIvmoc;LCb/FjjWA4N;)V", "self", "LBb/LNd998w;", "output", "LAb/XbU7b;", "serialDesc", "", "eLbhX59K", "(LXp/U080F;LBb/LNd998w;LAb/XbU7b;)V", "eszJ2B0a", "LXp/SFMiYa;", "()LXp/SFMiYa;", "setCampaign", "(LXp/SFMiYa;)V", "getCampaign$annotations", "()V", "aXYSYCVY", "LXp/NUIvmoc;", "()LXp/NUIvmoc;", "setGame", "(LXp/NUIvmoc;)V", "getGame$annotations", "Companion", "MY3jR", "AAnYcst", "cashback-multiplatform"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U080F {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public NUIvmoc game;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public SFMiYa campaign;

    /* JADX INFO: renamed from: Xp.U080F$AAnYcst, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public Companion() {
        }

        public final p739yb.AAnYcst serializer() {
            return MY3jR.eszJ2B0a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ U080F(int i10, SFMiYa sFMiYa, NUIvmoc nUIvmoc, FjjWA4N fjjWA4N) {
        if ((i10 & 1) == 0) {
            this.campaign = null;
        } else {
            this.campaign = sFMiYa;
        }
        if ((i10 & 2) == 0) {
            this.game = null;
        } else {
            this.game = nUIvmoc;
        }
    }

    public static final /* synthetic */ void eLbhX59K(U080F self, Bb.LNd998w output, Ab.XbU7b serialDesc) {
        if (output.rtsRj(serialDesc, 0) || self.campaign != null) {
            output.uTIfLNK0(serialDesc, 0, SFMiYa.MY3jR.eszJ2B0a, self.campaign);
        }
        if (!output.rtsRj(serialDesc, 1) && self.game == null) {
            return;
        }
        output.uTIfLNK0(serialDesc, 1, NUIvmoc.MY3jR.eszJ2B0a, self.game);
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final NUIvmoc getGame() {
        return this.game;
    }

    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
    public final SFMiYa getCampaign() {
        return this.campaign;
    }
}
