function seleccionarColor(btn) {
    const contenedor = btn.parentElement;
    if (!contenedor) return;
    contenedor.querySelectorAll('.color-btn').forEach(el => el.classList.remove('selected'));
    btn.classList.add('selected');

    const card = btn.closest('.card');
    const enlace = card?.querySelector('.btn-cotizar');
    if (enlace && enlace.href.includes('text=')) {
        const url = new URL(enlace.href);
        const textoActual = url.searchParams.get('text') || '';
        const baseTexto = textoActual.split(' | Color:')[0];
        url.searchParams.set('text', `${baseTexto} | Color: ${btn.textContent.trim()}`);
        enlace.href = url.toString();
    }
}
