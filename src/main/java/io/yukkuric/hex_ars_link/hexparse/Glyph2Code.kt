package io.yukkuric.hex_ars_link.hexparse

import com.hollingsworth.arsnouveau.ArsNouveau
import io.yukkuric.hex_ars_link.iota.GlyphIota
import io.yukkuric.hexparse.legacy.toIota
import io.yukkuric.hexparse.parsers.nbt2str.INbt2Str
import net.minecraft.nbt.CompoundTag

object Glyph2Code : INbt2Str {
    override fun match(node: CompoundTag) = isType(node, GlyphIota.ID.toString())

    override fun parse(node: CompoundTag): String {
        val id = (node.toIota() as GlyphIota).key
        val namespace = id.namespace
        var path = id.path
        if (path.startsWith("glyph_")) path = path.substring(6)
        if (namespace != ArsNouveau.MODID) path = "$namespace:$path"
        return "glyph_$path"
    }
}