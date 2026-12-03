.class public final LQ1/l;
.super LK1/p;
.source "SourceFile"


# static fields
.field public static final l:LQ1/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LQ1/l;

    .line 2
    .line 3
    invoke-direct {v0}, LK1/p;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQ1/l;->l:LQ1/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(Lw1/i;Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object p1, LQ1/d;->m:LQ1/d;

    .line 2
    .line 3
    sget-object v0, LQ1/k;->h:LQ1/i;

    .line 4
    .line 5
    iget-object p1, p1, LQ1/g;->l:LQ1/b;

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, LQ1/b;->b(Ljava/lang/Runnable;LQ1/i;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
