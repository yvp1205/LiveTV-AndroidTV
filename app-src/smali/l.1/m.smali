.class public Ll/m;
.super Ll/l;
.source "SourceFile"


# instance fields
.field public n:Lh/a;

.field public o:Lh/a;

.field public p:Lh/a;


# direct methods
.method public constructor <init>(Ll/q;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ll/l;-><init>(Ll/q;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Ll/m;->n:Lh/a;

    .line 6
    .line 7
    iput-object p1, p0, Ll/m;->o:Lh/a;

    .line 8
    .line 9
    iput-object p1, p0, Ll/m;->p:Lh/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public f()Lh/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ll/m;->o:Lh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ll/j;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Lio/flutter/plugin/platform/o;->u(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lh/a;->b(Landroid/graphics/Insets;)Lh/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Ll/m;->o:Lh/a;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Ll/m;->o:Lh/a;

    .line 18
    .line 19
    return-object v0
.end method

.method public h()Lh/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ll/m;->n:Lh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ll/j;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Lio/flutter/plugin/platform/o;->x(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lh/a;->b(Landroid/graphics/Insets;)Lh/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Ll/m;->n:Lh/a;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Ll/m;->n:Lh/a;

    .line 18
    .line 19
    return-object v0
.end method

.method public j()Lh/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ll/m;->p:Lh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ll/j;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, Lio/flutter/plugin/platform/o;->a(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lh/a;->b(Landroid/graphics/Insets;)Lh/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Ll/m;->p:Lh/a;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Ll/m;->p:Lh/a;

    .line 18
    .line 19
    return-object v0
.end method

.method public p(Lh/a;)V
    .locals 0

    .line 1
    return-void
.end method
