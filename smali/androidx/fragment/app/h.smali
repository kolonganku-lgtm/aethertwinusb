###### Class androidx.fragment.app.h (androidx.fragment.app.h)
.class public Landroidx/fragment/app/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/fragment/app/x0$d;

.field public final synthetic e:Landroidx/fragment/app/x0$d;

.field public final synthetic f:Z

.field public final synthetic g:Lo/a;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/c;Landroidx/fragment/app/x0$d;Landroidx/fragment/app/x0$d;ZLo/a;)V
    .registers 6

    .line 1
    iput-object p2, p0, Landroidx/fragment/app/h;->d:Landroidx/fragment/app/x0$d;

    iput-object p3, p0, Landroidx/fragment/app/h;->e:Landroidx/fragment/app/x0$d;

    iput-boolean p4, p0, Landroidx/fragment/app/h;->f:Z

    iput-object p5, p0, Landroidx/fragment/app/h;->g:Lo/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/h;->d:Landroidx/fragment/app/x0$d;

    .line 2
    iget-object v0, v0, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 3
    iget-object v1, p0, Landroidx/fragment/app/h;->e:Landroidx/fragment/app/x0$d;

    .line 4
    iget-object v1, v1, Landroidx/fragment/app/x0$d;->c:Landroidx/fragment/app/n;

    .line 5
    iget-boolean v2, p0, Landroidx/fragment/app/h;->f:Z

    iget-object v3, p0, Landroidx/fragment/app/h;->g:Lo/a;

    const/4 v4, 0x0

    .line 6
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/fragment/app/q0;->c(Landroidx/fragment/app/n;Landroidx/fragment/app/n;ZLo/a;Z)V

    return-void
.end method
