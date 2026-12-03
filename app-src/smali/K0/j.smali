.class public final LK0/j;
.super LE1/i;
.source "SourceFile"

# interfaces
.implements LD1/a;


# instance fields
.field public final synthetic k:LK0/b;

.field public final synthetic l:LK0/i;


# direct methods
.method public constructor <init>(LK0/b;LK0/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK0/j;->k:LK0/b;

    .line 2
    .line 3
    iput-object p2, p0, LK0/j;->l:LK0/i;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, LE1/i;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LK0/j;->k:LK0/b;

    .line 2
    .line 3
    iget-object v0, v0, LK0/b;->k:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LL0/a;

    .line 6
    .line 7
    iget-object v1, p0, LK0/j;->l:LK0/i;

    .line 8
    .line 9
    invoke-interface {v0, v1}, LL0/a;->b(LK0/i;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lu1/g;->a:Lu1/g;

    .line 13
    .line 14
    return-object v0
.end method
