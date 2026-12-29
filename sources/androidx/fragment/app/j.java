package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;

/* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
/* JADX INFO: loaded from: classes.dex */
class j implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f1615f;

    j(l lVar) {
        this.f1615f = lVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (f.class.getName().equals(str)) {
            return new f(context, attributeSet, this.f1615f);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.l.c.f569a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(a.l.c.f570b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.l.c.f571c, -1);
        String string = typedArrayObtainStyledAttributes.getString(a.l.c.f572d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !h.isFragmentClass(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentY = resourceId != -1 ? this.f1615f.Y(resourceId) : null;
        if (fragmentY == null && string != null) {
            fragmentY = this.f1615f.Z(string);
        }
        if (fragmentY == null && id != -1) {
            fragmentY = this.f1615f.Y(id);
        }
        if (l.t0(2)) {
            Log.v("FragmentManager", "onCreateView: id=0x" + Integer.toHexString(resourceId) + " fname=" + attributeValue + " existing=" + fragmentY);
        }
        if (fragmentY == null) {
            fragmentY = this.f1615f.i0().instantiate(context.getClassLoader(), attributeValue);
            fragmentY.mFromLayout = true;
            fragmentY.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentY.mContainerId = id;
            fragmentY.mTag = string;
            fragmentY.mInLayout = true;
            l lVar = this.f1615f;
            fragmentY.mFragmentManager = lVar;
            i<?> iVar = lVar.o;
            fragmentY.mHost = iVar;
            fragmentY.onInflate(iVar.e(), attributeSet, fragmentY.mSavedFragmentState);
            this.f1615f.d(fragmentY);
            this.f1615f.E0(fragmentY);
        } else {
            if (fragmentY.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentY.mInLayout = true;
            i<?> iVar2 = this.f1615f.o;
            fragmentY.mHost = iVar2;
            fragmentY.onInflate(iVar2.e(), attributeSet, fragmentY.mSavedFragmentState);
        }
        l lVar2 = this.f1615f;
        if (lVar2.n >= 1 || !fragmentY.mFromLayout) {
            lVar2.E0(fragmentY);
        } else {
            lVar2.F0(fragmentY, 1);
        }
        View view2 = fragmentY.mView;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (fragmentY.mView.getTag() == null) {
                fragmentY.mView.setTag(string);
            }
            return fragmentY.mView;
        }
        throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
    }
}
