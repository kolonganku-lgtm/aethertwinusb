###### Class e.l (e.l)
.class public Le/l;
.super Li0/t;
.source "SourceFile"


# instance fields
.field public final synthetic a:Le/h;


# direct methods
.method public constructor <init>(Le/h;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le/l;->a:Le/h;

    invoke-direct {p0}, Li0/t;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object p1, p0, Le/l;->a:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 2
    iget-object p1, p0, Le/l;->a:Le/h;

    iget-object p1, p1, Le/h;->v:Li0/r;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Li0/r;->d(Li0/s;)Li0/r;

    .line 3
    iget-object p1, p0, Le/l;->a:Le/h;

    iput-object v0, p1, Le/h;->v:Li0/r;

    return-void
.end method

.method public b(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object p1, p0, Le/l;->a:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 2
    iget-object p1, p0, Le/l;->a:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v0, 0x20

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->sendAccessibilityEvent(I)V

    .line 3
    iget-object p1, p0, Le/l;->a:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_2c

    .line 4
    iget-object p1, p0, Le/l;->a:Le/h;

    iget-object p1, p1, Le/h;->s:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 5
    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    :cond_2c
    return-void
.end method
