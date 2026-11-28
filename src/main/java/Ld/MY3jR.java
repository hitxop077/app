package Ld;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import net.one97.paytm.common.entity.home.ITabFragment;
import p562sd.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LLd/MY3jR;", "Lsd/HicDZW;", "Lnet/one97/paytm/common/entity/home/ITabFragment;", "<init>", "()V", "ekiPo", "()LLd/MY3jR;", "", "isCurrentFragment", "", "onForeGround", "(Z)V", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MY3jR extends HicDZW implements ITabFragment {
    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public boolean onBackPressed() {
        return ITabFragment.DefaultImpls.onBackPressed(this);
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public RecyclerView onRVScroll() {
        return ITabFragment.DefaultImpls.onRVScroll(this);
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onTabUnselected() {
        ITabFragment.DefaultImpls.onTabUnselected(this);
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    /* JADX INFO: renamed from: ekiPo, reason: merged with bridge method [inline-methods] */
    public MY3jR getFragment() {
        return this;
    }

    @Override // net.one97.paytm.common.entity.home.ITabFragment
    public void onForeGround(boolean isCurrentFragment) {
    }
}
