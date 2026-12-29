package a.a.o;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* JADX INFO: compiled from: ContextThemeWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f93a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources.Theme f94b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f95c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Configuration f96d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Resources f97e;

    public d() {
        super(null);
    }

    private Resources b() {
        if (this.f97e == null) {
            Configuration configuration = this.f96d;
            if (configuration == null) {
                this.f97e = super.getResources();
            } else if (Build.VERSION.SDK_INT >= 17) {
                this.f97e = createConfigurationContext(configuration).getResources();
            } else {
                Resources resources = super.getResources();
                Configuration configuration2 = new Configuration(resources.getConfiguration());
                configuration2.updateFrom(this.f96d);
                this.f97e = new Resources(resources.getAssets(), resources.getDisplayMetrics(), configuration2);
            }
        }
        return this.f97e;
    }

    private void d() {
        boolean z = this.f94b == null;
        if (z) {
            this.f94b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f94b.setTo(theme);
            }
        }
        e(this.f94b, this.f93a, z);
    }

    public void a(Configuration configuration) {
        if (this.f97e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f96d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f96d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f93a;
    }

    protected void e(Resources.Theme theme, int i, boolean z) {
        theme.applyStyle(i, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f95c == null) {
            this.f95c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f95c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f94b;
        if (theme != null) {
            return theme;
        }
        if (this.f93a == 0) {
            this.f93a = a.a.i.f48f;
        }
        d();
        return this.f94b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        if (this.f93a != i) {
            this.f93a = i;
            d();
        }
    }

    public d(Context context, int i) {
        super(context);
        this.f93a = i;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f94b = theme;
    }
}
