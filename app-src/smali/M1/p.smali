.class public final LM1/p;
.super LE1/i;
.source "SourceFile"

# interfaces
.implements LD1/l;


# instance fields
.field public final synthetic k:LK1/e;


# direct methods
.method public constructor <init>(LK1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM1/p;->k:LK1/e;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, LE1/i;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, LM1/p;->k:LK1/e;

    .line 4
    .line 5
    sget-object v0, Lu1/g;->a:Lu1/g;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, LK1/e;->resumeWith(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
