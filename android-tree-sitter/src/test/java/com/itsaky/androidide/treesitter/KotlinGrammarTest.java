/*
 *  This file is part of android-tree-sitter.
 *
 *  android-tree-sitter library is free software; you can redistribute it and/or
 *  modify it under the terms of the GNU Lesser General Public
 *  License as published by the Free Software Foundation; either
 *  version 2.1 of the License, or (at your option) any later version.
 *
 *  android-tree-sitter library is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 *  Lesser General Public License for more details.
 *
 *   You should have received a copy of the GNU General Public License
 *  along with android-tree-sitter.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.itsaky.androidide.treesitter;

import static com.google.common.truth.Truth.assertWithMessage;

import com.itsaky.androidide.treesitter.kotlin.TSLanguageKotlin;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;

@RunWith(RobolectricTestRunner.class)
public class KotlinGrammarTest extends TreeSitterTest {

  @Test
  public void testNewerSyntax() {
    final var sources = new String[]{
      "fun interface F { fun f() }",
      "fun f() { for (i in 0..<n) { } }",
      "fun f() { when (a) { is B if b.c -> d; else -> e } }",
      "val a = $$\"$b $$c\"",
      "context(a: A) fun f() {}",
      "enum class E { A, B; fun f() {} }",
      "class A : B by c {\n  val a = 1\n  init { }\n}",
      "val a = \"\u0628 ${b.c} \\n\"",
    };

    try (final var parser = TSParser.create()) {
      parser.setLanguage(TSLanguageKotlin.getInstance());
      for (final var source : sources) {
        try (final var tree = parser.parseString(source)) {
          assertWithMessage(source + "\n" + tree.getRootNode().getNodeString())
            .that(tree.getRootNode().hasErrors()).isFalse();
        }
      }
    }
  }
}
