.class public abstract LZ/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/J;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lo/N;

    invoke-direct {v0}, Lo/N;-><init>()V

    iput-object v0, p0, LZ/d;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ/d;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a()Lo/w;
.end method

.method public abstract b(Landroid/content/Context;)LL/B;
.end method

.method public abstract c(JI)V
.end method
