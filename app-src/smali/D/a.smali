.class public final LD/a;
.super Lu/g;
.source "SourceFile"


# instance fields
.field public n:Landroid/graphics/Bitmap;

.field public final synthetic o:LD/b;


# direct methods
.method public constructor <init>(LD/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ls/d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD/a;->o:LD/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LD/a;->n:Landroid/graphics/Bitmap;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ls/d;->k:I

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lu/g;->l:J

    .line 10
    .line 11
    iput-boolean v0, p0, Lu/g;->m:Z

    .line 12
    .line 13
    return-void
.end method

.method public final i()V
    .locals 1

    .line 1
    iget-object v0, p0, LD/a;->o:LD/b;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LD/b;->k(Lu/g;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
