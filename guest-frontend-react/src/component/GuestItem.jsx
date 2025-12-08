import React from 'react'

function GuestItem() {
    return (
        <tr className="guest_item" key={guest.guestNo}>
            <td width="50" align="center" bgcolor="ffffff" height="20">
                {guest.guestNo}
            </td>
            <td width="300" bgcolor="ffffff" style={{ paddingLeft: 10 }}>
                <a
                    href={`#guest_view/${guest.guestNo}`}
                    className="user guest_item_a"
                    guest_no="124"
                >
                    {guest.guestTitle}
                </a>
            </td>
            <td width="120" align="center" bgcolor="ffffff">
                {guest.guestName}
            </td>
            <td width="120" align="center" bgcolor="ffffff">
                {guest.guestDate.substring(0, 10)}
            </td>
        </tr>
    )
}

export default GuestItem
